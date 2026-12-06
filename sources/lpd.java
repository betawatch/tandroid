// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class lpd implements rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fsd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ lpd(fsd fsdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = fsdVar;
        this.c = str;
        this.d = str2;
    }

    @Override // rg9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                fsd fsdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                ouf oufVar = (ouf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                r4f.j("Not connected to device", fsdVar.G == 2);
                ckd ckdVar = (ckd) oufVar.k();
                Parcel R = ckdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = ntd.a;
                R.writeInt(0);
                ckdVar.W(R, 14);
                synchronized (fsdVar.s) {
                    if (fsdVar.p != null) {
                        fsdVar.i(2477);
                    }
                    fsdVar.p = taskCompletionSource;
                }
                return;
            default:
                fsd fsdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                ouf oufVar2 = (ouf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = fsdVar2.C;
                long incrementAndGet = fsdVar2.r.incrementAndGet();
                r4f.j("Not connected to device", fsdVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    ckd ckdVar2 = (ckd) oufVar2.k();
                    Parcel R2 = ckdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    ckdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
