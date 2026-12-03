// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pkf extends tpb implements ih0 {
    public TaskCompletionSource d;
    public final /* synthetic */ osd[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pkf(osd[] osdVarArr) {
        super(null, false, 9004);
        this.e = osdVarArr;
    }

    @Override // ih0
    public final void a(sj9 sj9Var) {
        Exception cl4Var;
        Status status = (Status) sj9Var;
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
                cl4Var = new cl4(str);
                break;
            case 17511:
                cl4Var = new cl4(str);
                break;
            case 17512:
            default:
                cl4Var = new xk4(str);
                break;
            case 17513:
                cl4Var = new cl4(str);
                break;
            case 17514:
                cl4Var = new igd(str);
                break;
        }
        taskCompletionSource.setException(cl4Var);
    }

    @Override // tpb
    public final void c(m35 m35Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        rgd rgdVar = (rgd) ((shd) m35Var).k();
        o73 o73Var = new o73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = yrd.a;
        obtain.writeStrongBinder(o73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            rgdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
