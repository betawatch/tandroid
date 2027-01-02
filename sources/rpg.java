// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class rpg implements ma9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ isg b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ rpg(isg isgVar, String str, String str2, byte b) {
        this.a = b;
        this.b = isgVar;
        this.c = str;
        this.d = str2;
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                isg isgVar = this.b;
                String str = this.c;
                String str2 = this.d;
                jui juiVar = (jui) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                c7i.j("Not connected to device", isgVar.G == 2);
                jkg jkgVar = (jkg) juiVar.k();
                Parcel R = jkgVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = rtg.a;
                R.writeInt(0);
                jkgVar.W(R, 14);
                synchronized (isgVar.s) {
                    if (isgVar.p != null) {
                        isgVar.i(2477);
                    }
                    isgVar.p = taskCompletionSource;
                }
                return;
            default:
                isg isgVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                jui juiVar2 = (jui) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = isgVar2.C;
                long incrementAndGet = isgVar2.r.incrementAndGet();
                c7i.j("Not connected to device", isgVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    jkg jkgVar2 = (jkg) juiVar2.k();
                    Parcel R2 = jkgVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    jkgVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
