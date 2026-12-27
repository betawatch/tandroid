// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fof implements cr9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yqf b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ fof(yqf yqfVar, String str, String str2, byte b) {
        this.a = b;
        this.b = yqfVar;
        this.c = str;
        this.d = str2;
    }

    @Override // cr9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                yqf yqfVar = this.b;
                String str = this.c;
                String str2 = this.d;
                eth ethVar = (eth) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                g4h.j("Not connected to device", yqfVar.G == 2);
                zif zifVar = (zif) ethVar.k();
                Parcel R = zifVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = hsf.a;
                R.writeInt(0);
                zifVar.W(R, 14);
                synchronized (yqfVar.s) {
                    if (yqfVar.p != null) {
                        yqfVar.i(2477);
                    }
                    yqfVar.p = taskCompletionSource;
                }
                return;
            default:
                yqf yqfVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                eth ethVar2 = (eth) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = yqfVar2.C;
                long incrementAndGet = yqfVar2.r.incrementAndGet();
                g4h.j("Not connected to device", yqfVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    zif zifVar2 = (zif) ethVar2.k();
                    Parcel R2 = zifVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    zifVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
