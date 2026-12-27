// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qmf implements dq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jpf b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ qmf(jpf jpfVar, String str, String str2, byte b) {
        this.a = b;
        this.b = jpfVar;
        this.c = str;
        this.d = str2;
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                jpf jpfVar = this.b;
                String str = this.c;
                String str2 = this.d;
                prh prhVar = (prh) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                t2h.j("Not connected to device", jpfVar.G == 2);
                khf khfVar = (khf) prhVar.k();
                Parcel R = khfVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = sqf.a;
                R.writeInt(0);
                khfVar.W(R, 14);
                synchronized (jpfVar.s) {
                    if (jpfVar.p != null) {
                        jpfVar.i(2477);
                    }
                    jpfVar.p = taskCompletionSource;
                }
                return;
            default:
                jpf jpfVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                prh prhVar2 = (prh) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = jpfVar2.C;
                long incrementAndGet = jpfVar2.r.incrementAndGet();
                t2h.j("Not connected to device", jpfVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    khf khfVar2 = (khf) prhVar2.k();
                    Parcel R2 = khfVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    khfVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
