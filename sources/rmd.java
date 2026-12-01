// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class rmd implements me9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lpd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ rmd(lpd lpdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = lpdVar;
        this.c = str;
        this.d = str2;
    }

    @Override // me9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                lpd lpdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                trf trfVar = (trf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                x1f.j("Not connected to device", lpdVar.G == 2);
                jhd jhdVar = (jhd) trfVar.k();
                Parcel R = jhdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = tqd.a;
                R.writeInt(0);
                jhdVar.W(R, 14);
                synchronized (lpdVar.s) {
                    if (lpdVar.p != null) {
                        lpdVar.i(2477);
                    }
                    lpdVar.p = taskCompletionSource;
                }
                return;
            default:
                lpd lpdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                trf trfVar2 = (trf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = lpdVar2.C;
                long incrementAndGet = lpdVar2.r.incrementAndGet();
                x1f.j("Not connected to device", lpdVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    jhd jhdVar2 = (jhd) trfVar2.k();
                    Parcel R2 = jhdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    jhdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
