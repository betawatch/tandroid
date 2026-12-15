// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bsd implements si9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uud b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ bsd(uud uudVar, String str, String str2, byte b) {
        this.a = b;
        this.b = uudVar;
        this.c = str;
        this.d = str2;
    }

    @Override // si9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                uud uudVar = this.b;
                String str = this.c;
                String str2 = this.d;
                dxf dxfVar = (dxf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                l7f.j("Not connected to device", uudVar.G == 2);
                smd smdVar = (smd) dxfVar.k();
                Parcel R = smdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = cwd.a;
                R.writeInt(0);
                smdVar.W(R, 14);
                synchronized (uudVar.s) {
                    if (uudVar.p != null) {
                        uudVar.i(2477);
                    }
                    uudVar.p = taskCompletionSource;
                }
                return;
            default:
                uud uudVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                dxf dxfVar2 = (dxf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = uudVar2.C;
                long incrementAndGet = uudVar2.r.incrementAndGet();
                l7f.j("Not connected to device", uudVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    smd smdVar2 = (smd) dxfVar2.k();
                    Parcel R2 = smdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    smdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
