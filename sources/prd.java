// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class prd implements oi9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iud b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ prd(iud iudVar, String str, String str2, byte b) {
        this.a = b;
        this.b = iudVar;
        this.c = str;
        this.d = str2;
    }

    @Override // oi9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                iud iudVar = this.b;
                String str = this.c;
                String str2 = this.d;
                rwf rwfVar = (rwf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                z6f.j("Not connected to device", iudVar.G == 2);
                hmd hmdVar = (hmd) rwfVar.k();
                Parcel R = hmdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = qvd.a;
                R.writeInt(0);
                hmdVar.W(R, 14);
                synchronized (iudVar.s) {
                    if (iudVar.p != null) {
                        iudVar.i(2477);
                    }
                    iudVar.p = taskCompletionSource;
                }
                return;
            default:
                iud iudVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                rwf rwfVar2 = (rwf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = iudVar2.C;
                long incrementAndGet = iudVar2.r.incrementAndGet();
                z6f.j("Not connected to device", iudVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    hmd hmdVar2 = (hmd) rwfVar2.k();
                    Parcel R2 = hmdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    hmdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
