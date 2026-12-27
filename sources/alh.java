// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class alh extends lnd implements dj0 {
    public TaskCompletionSource d;
    public final /* synthetic */ dtf[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public alh(dtf[] dtfVarArr) {
        super(null, false, 9004);
        this.e = dtfVarArr;
    }

    @Override // dj0
    public final void a(qv9 qv9Var) {
        Exception zq4Var;
        Status status = (Status) qv9Var;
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
                zq4Var = new zq4(str);
                break;
            case 17511:
                zq4Var = new zq4(str);
                break;
            case 17512:
            default:
                zq4Var = new uq4(str);
                break;
            case 17513:
                zq4Var = new zq4(str);
                break;
            case 17514:
                zq4Var = new ehf(str);
                break;
        }
        taskCompletionSource.setException(zq4Var);
    }

    @Override // lnd
    public final void c(sb5 sb5Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        mhf mhfVar = (mhf) ((kif) sb5Var).k();
        ia3 ia3Var = new ia3(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = nsf.a;
        obtain.writeStrongBinder(ia3Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            mhfVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
