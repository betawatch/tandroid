// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class p3e implements iq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i6e b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ p3e(i6e i6eVar, String str, String str2, byte b) {
        this.a = b;
        this.b = i6eVar;
        this.c = str;
        this.d = str2;
    }

    @Override // iq9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                i6e i6eVar = this.b;
                String str = this.c;
                String str2 = this.d;
                o8g o8gVar = (o8g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                rjf.j("Not connected to device", i6eVar.G == 2);
                jyd jydVar = (jyd) o8gVar.k();
                Parcel R = jydVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = r7e.a;
                R.writeInt(0);
                jydVar.W(R, 14);
                synchronized (i6eVar.s) {
                    if (i6eVar.p != null) {
                        i6eVar.i(2477);
                    }
                    i6eVar.p = taskCompletionSource;
                }
                return;
            default:
                i6e i6eVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                o8g o8gVar2 = (o8g) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = i6eVar2.C;
                long incrementAndGet = i6eVar2.r.incrementAndGet();
                rjf.j("Not connected to device", i6eVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    jyd jydVar2 = (jyd) o8gVar2.k();
                    Parcel R2 = jydVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    jydVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
