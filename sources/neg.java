// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class neg implements xh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ghg b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ neg(ghg ghgVar, String str, String str2, byte b) {
        this.a = b;
        this.b = ghgVar;
        this.c = str;
        this.d = str2;
    }

    @Override // xh9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ghg ghgVar = this.b;
                String str = this.c;
                String str2 = this.d;
                lji ljiVar = (lji) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                dvh.j("Not connected to device", ghgVar.G == 2);
                g9g g9gVar = (g9g) ljiVar.k();
                Parcel R = g9gVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = pig.a;
                R.writeInt(0);
                g9gVar.W(R, 14);
                synchronized (ghgVar.s) {
                    if (ghgVar.p != null) {
                        ghgVar.i(2477);
                    }
                    ghgVar.p = taskCompletionSource;
                }
                return;
            default:
                ghg ghgVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                lji ljiVar2 = (lji) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = ghgVar2.C;
                long incrementAndGet = ghgVar2.r.incrementAndGet();
                dvh.j("Not connected to device", ghgVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    g9g g9gVar2 = (g9g) ljiVar2.k();
                    Parcel R2 = g9gVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    g9gVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
