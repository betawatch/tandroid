// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class rnd implements cf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lqd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ rnd(lqd lqdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = lqdVar;
        this.c = str;
        this.d = str2;
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                lqd lqdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                tsf tsfVar = (tsf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                v2f.j("Not connected to device", lqdVar.G == 2);
                iid iidVar = (iid) tsfVar.k();
                Parcel R = iidVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = trd.a;
                R.writeInt(0);
                iidVar.W(R, 14);
                synchronized (lqdVar.s) {
                    if (lqdVar.p != null) {
                        lqdVar.i(2477);
                    }
                    lqdVar.p = taskCompletionSource;
                }
                return;
            default:
                lqd lqdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                tsf tsfVar2 = (tsf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = lqdVar2.C;
                long incrementAndGet = lqdVar2.r.incrementAndGet();
                v2f.j("Not connected to device", lqdVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    iid iidVar2 = (iid) tsfVar2.k();
                    Parcel R2 = iidVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    iidVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
