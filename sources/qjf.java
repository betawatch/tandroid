// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qjf extends bpb implements vg0 {
    public TaskCompletionSource d;
    public final /* synthetic */ prd[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qjf(prd[] prdVarArr) {
        super(null, false, 9004);
        this.e = prdVarArr;
    }

    @Override // vg0
    public final void a(dj9 dj9Var) {
        Exception jk4Var;
        Status status = (Status) dj9Var;
        boolean b = status.b();
        TaskCompletionSource taskCompletionSource = this.d;
        if (b) {
            taskCompletionSource.setResult(null);
            return;
        }
        String str = status.b;
        if (str == null || str.isEmpty()) {
            str = "User Action indexing error, please try again.";
        }
        switch (status.a) {
            case 17510:
                jk4Var = new jk4(str);
                break;
            case 17511:
                jk4Var = new jk4(str);
                break;
            case 17512:
            default:
                jk4Var = new ek4(str);
                break;
            case 17513:
                jk4Var = new jk4(str);
                break;
            case 17514:
                jk4Var = new kfd(str);
                break;
        }
        taskCompletionSource.setException(jk4Var);
    }

    @Override // bpb
    public final void c(s25 s25Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        tfd tfdVar = (tfd) ((ugd) s25Var).k();
        v63 v63Var = new v63(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = zqd.a;
        obtain.writeStrongBinder(v63Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            tfdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
