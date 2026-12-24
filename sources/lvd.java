// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class lvd implements pk9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fyd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ lvd(fyd fydVar, String str, String str2, byte b) {
        this.a = b;
        this.b = fydVar;
        this.c = str;
        this.d = str2;
    }

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                fyd fydVar = this.b;
                String str = this.c;
                String str2 = this.d;
                n0g n0gVar = (n0g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                raf.j("Not connected to device", fydVar.G == 2);
                cqd cqdVar = (cqd) n0gVar.k();
                Parcel R = cqdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = ozd.a;
                R.writeInt(0);
                cqdVar.W(R, 14);
                synchronized (fydVar.s) {
                    if (fydVar.p != null) {
                        fydVar.i(2477);
                    }
                    fydVar.p = taskCompletionSource;
                }
                return;
            default:
                fyd fydVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                n0g n0gVar2 = (n0g) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = fydVar2.C;
                long incrementAndGet = fydVar2.r.incrementAndGet();
                raf.j("Not connected to device", fydVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    cqd cqdVar2 = (cqd) n0gVar2.k();
                    Parcel R2 = cqdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    cqdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
