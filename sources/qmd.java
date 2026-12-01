// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qmd implements le9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kpd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ qmd(kpd kpdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = kpdVar;
        this.c = str;
        this.d = str2;
    }

    @Override // le9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                kpd kpdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                srf srfVar = (srf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                w1f.j("Not connected to device", kpdVar.G == 2);
                ihd ihdVar = (ihd) srfVar.k();
                Parcel R = ihdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = sqd.a;
                R.writeInt(0);
                ihdVar.W(R, 14);
                synchronized (kpdVar.s) {
                    if (kpdVar.p != null) {
                        kpdVar.i(2477);
                    }
                    kpdVar.p = taskCompletionSource;
                }
                return;
            default:
                kpd kpdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                srf srfVar2 = (srf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = kpdVar2.C;
                long incrementAndGet = kpdVar2.r.incrementAndGet();
                w1f.j("Not connected to device", kpdVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    ihd ihdVar2 = (ihd) srfVar2.k();
                    Parcel R2 = ihdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    ihdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
