// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u1g extends g4c implements gj0 {
    public TaskCompletionSource d;
    public final /* synthetic */ w9e[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1g(w9e[] w9eVarArr) {
        super(null, false, 9004);
        this.e = w9eVarArr;
    }

    @Override // gj0
    public final void a(vv9 vv9Var) {
        Exception ir4Var;
        Status status = (Status) vv9Var;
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
                ir4Var = new ir4(str);
                break;
            case 17511:
                ir4Var = new ir4(str);
                break;
            case 17512:
            default:
                ir4Var = new dr4(str);
                break;
            case 17513:
                ir4Var = new ir4(str);
                break;
            case 17514:
                ir4Var = new xxd(str);
                break;
        }
        taskCompletionSource.setException(ir4Var);
    }

    @Override // g4c
    public final void c(yb5 yb5Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        fyd fydVar = (fyd) ((dzd) yb5Var).k();
        ra3 ra3Var = new ra3(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = g9e.a;
        obtain.writeStrongBinder(ra3Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            fydVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
