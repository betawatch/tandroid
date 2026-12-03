// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class qnd implements bf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kqd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ qnd(kqd kqdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = kqdVar;
        this.c = str;
        this.d = str2;
    }

    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                kqd kqdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                ssf ssfVar = (ssf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                u2f.j("Not connected to device", kqdVar.G == 2);
                hid hidVar = (hid) ssfVar.k();
                Parcel R = hidVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = srd.a;
                R.writeInt(0);
                hidVar.W(R, 14);
                synchronized (kqdVar.s) {
                    if (kqdVar.p != null) {
                        kqdVar.i(2477);
                    }
                    kqdVar.p = taskCompletionSource;
                }
                return;
            default:
                kqd kqdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                ssf ssfVar2 = (ssf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = kqdVar2.C;
                long incrementAndGet = kqdVar2.r.incrementAndGet();
                u2f.j("Not connected to device", kqdVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    hid hidVar2 = (hid) ssfVar2.k();
                    Parcel R2 = hidVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    hidVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
