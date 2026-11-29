// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class hkd implements kc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ and b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ hkd(and andVar, String str, String str2, byte b) {
        this.a = b;
        this.b = andVar;
        this.c = str;
        this.d = str2;
    }

    @Override // kc9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                and andVar = this.b;
                String str = this.c;
                String str2 = this.d;
                kpf kpfVar = (kpf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                hze.j("Not connected to device", andVar.G == 2);
                zed zedVar = (zed) kpfVar.k();
                Parcel R = zedVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = jod.a;
                R.writeInt(0);
                zedVar.W(R, 14);
                synchronized (andVar.s) {
                    if (andVar.p != null) {
                        andVar.i(2477);
                    }
                    andVar.p = taskCompletionSource;
                }
                return;
            default:
                and andVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                kpf kpfVar2 = (kpf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = andVar2.C;
                long incrementAndGet = andVar2.r.incrementAndGet();
                hze.j("Not connected to device", andVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    zed zedVar2 = (zed) kpfVar2.k();
                    Parcel R2 = zedVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    zedVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
