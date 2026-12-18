// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hzf extends f2c implements gi0 {
    public TaskCompletionSource d;
    public final /* synthetic */ h7e[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hzf(h7e[] h7eVarArr) {
        super(null, false, 9004);
        this.e = h7eVarArr;
    }

    @Override // gi0
    public final void a(eu9 eu9Var) {
        Exception bq4Var;
        Status status = (Status) eu9Var;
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
                bq4Var = new bq4(str);
                break;
            case 17511:
                bq4Var = new bq4(str);
                break;
            case 17512:
            default:
                bq4Var = new wp4(str);
                break;
            case 17513:
                bq4Var = new bq4(str);
                break;
            case 17514:
                bq4Var = new jvd(str);
                break;
        }
        taskCompletionSource.setException(bq4Var);
    }

    @Override // f2c
    public final void c(oa5 oa5Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        rvd rvdVar = (rvd) ((pwd) oa5Var).k();
        n93 n93Var = new n93(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = r6e.a;
        obtain.writeStrongBinder(n93Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            rvdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
