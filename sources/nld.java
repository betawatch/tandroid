// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nld implements hd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ god b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ nld(god godVar, String str, String str2, byte b) {
        this.a = b;
        this.b = godVar;
        this.c = str;
        this.d = str2;
    }

    @Override // hd9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                god godVar = this.b;
                String str = this.c;
                String str2 = this.d;
                qqf qqfVar = (qqf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                r0f.j("Not connected to device", godVar.G == 2);
                fgd fgdVar = (fgd) qqfVar.k();
                Parcel R = fgdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = ppd.a;
                R.writeInt(0);
                fgdVar.W(R, 14);
                synchronized (godVar.s) {
                    if (godVar.p != null) {
                        godVar.i(2477);
                    }
                    godVar.p = taskCompletionSource;
                }
                return;
            default:
                god godVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                qqf qqfVar2 = (qqf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = godVar2.C;
                long incrementAndGet = godVar2.r.incrementAndGet();
                r0f.j("Not connected to device", godVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    fgd fgdVar2 = (fgd) qqfVar2.k();
                    Parcel R2 = fgdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    fgdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
