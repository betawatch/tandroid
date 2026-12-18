// default package

import android.os.Parcel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class emd implements OnCompleteListener, azb, qp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ emd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qp9
    public final void accept(Object obj, Object obj2) {
        uqd uqdVar = (uqd) this.b;
        qqd qqdVar = (qqd) obj;
        qqdVar.getClass();
        drd drdVar = new drd((TaskCompletionSource) obj2);
        brd brdVar = (brd) qqdVar.k();
        jp jpVar = new jp(new st2(-1, -1, 0, true), false);
        jpVar.c = false;
        xqd xqdVar = (xqd) brdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = ypd.a;
        obtain.writeStrongBinder(drdVar);
        obtain.writeInt(1);
        uqdVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        jpVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            xqdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // azb
    public final Object i() {
        zjd zjdVar = (zjd) this.b;
        Iterator it = ((Iterable) ((p8a) zjdVar.c).c(new xt9((byte) 23))).iterator();
        while (it.hasNext()) {
            ((re3) zjdVar.d).C((nc0) it.next(), 1, false);
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((sod) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }
}
