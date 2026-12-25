// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class l0g extends a3c implements gj0 {
    public TaskCompletionSource d;
    public final /* synthetic */ n8e[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0g(n8e[] n8eVarArr) {
        super(null, false, 9004);
        this.e = n8eVarArr;
    }

    @Override // gj0
    public final void a(vu9 vu9Var) {
        Exception gr4Var;
        Status status = (Status) vu9Var;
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
                gr4Var = new gr4(str);
                break;
            case 17511:
                gr4Var = new gr4(str);
                break;
            case 17512:
            default:
                gr4Var = new br4(str);
                break;
            case 17513:
                gr4Var = new gr4(str);
                break;
            case 17514:
                gr4Var = new owd(str);
                break;
        }
        taskCompletionSource.setException(gr4Var);
    }

    @Override // a3c
    public final void c(vb5 vb5Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        wwd wwdVar = (wwd) ((uxd) vb5Var).k();
        pa3 pa3Var = new pa3(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = x7e.a;
        obtain.writeStrongBinder(pa3Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            wwdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
