// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class dsd implements ui9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wud b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ dsd(wud wudVar, String str, String str2, byte b) {
        this.a = b;
        this.b = wudVar;
        this.c = str;
        this.d = str2;
    }

    @Override // ui9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                wud wudVar = this.b;
                String str = this.c;
                String str2 = this.d;
                fxf fxfVar = (fxf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                n7f.j("Not connected to device", wudVar.G == 2);
                umd umdVar = (umd) fxfVar.k();
                Parcel R = umdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = ewd.a;
                R.writeInt(0);
                umdVar.W(R, 14);
                synchronized (wudVar.s) {
                    if (wudVar.p != null) {
                        wudVar.i(2477);
                    }
                    wudVar.p = taskCompletionSource;
                }
                return;
            default:
                wud wudVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                fxf fxfVar2 = (fxf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = wudVar2.C;
                long incrementAndGet = wudVar2.r.incrementAndGet();
                n7f.j("Not connected to device", wudVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    umd umdVar2 = (umd) fxfVar2.k();
                    Parcel R2 = umdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    umdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
