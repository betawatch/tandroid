// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class gpd implements hg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ asd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ gpd(asd asdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = asdVar;
        this.c = str;
        this.d = str2;
    }

    @Override // hg9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                asd asdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                iuf iufVar = (iuf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                n4f.j("Not connected to device", asdVar.G == 2);
                wjd wjdVar = (wjd) iufVar.k();
                Parcel R = wjdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = itd.a;
                R.writeInt(0);
                wjdVar.W(R, 14);
                synchronized (asdVar.s) {
                    if (asdVar.p != null) {
                        asdVar.i(2477);
                    }
                    asdVar.p = taskCompletionSource;
                }
                return;
            default:
                asd asdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                iuf iufVar2 = (iuf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = asdVar2.C;
                long incrementAndGet = asdVar2.r.incrementAndGet();
                n4f.j("Not connected to device", asdVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    wjd wjdVar2 = (wjd) iufVar2.k();
                    Parcel R2 = wjdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    wjdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
