// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class hig implements pj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ alg b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ hig(alg algVar, String str, String str2, byte b) {
        this.a = b;
        this.b = algVar;
        this.c = str;
        this.d = str2;
    }

    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                alg algVar = this.b;
                String str = this.c;
                String str2 = this.d;
                fni fniVar = (fni) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                ryh.j("Not connected to device", algVar.G == 2);
                adg adgVar = (adg) fniVar.k();
                Parcel R = adgVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = jmg.a;
                R.writeInt(0);
                adgVar.W(R, 14);
                synchronized (algVar.s) {
                    if (algVar.p != null) {
                        algVar.i(2477);
                    }
                    algVar.p = taskCompletionSource;
                }
                return;
            default:
                alg algVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                fni fniVar2 = (fni) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = algVar2.C;
                long incrementAndGet = algVar2.r.incrementAndGet();
                ryh.j("Not connected to device", algVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    adg adgVar2 = (adg) fniVar2.k();
                    Parcel R2 = adgVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    adgVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
