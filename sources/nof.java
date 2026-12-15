// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nof extends rtb implements uh0 {
    public TaskCompletionSource d;
    public final /* synthetic */ mwd[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nof(mwd[] mwdVarArr) {
        super(null, false, 9004);
        this.e = mwdVarArr;
    }

    @Override // uh0
    public final void a(an9 an9Var) {
        Exception hm4Var;
        Status status = (Status) an9Var;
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
                hm4Var = new hm4(str);
                break;
            case 17511:
                hm4Var = new hm4(str);
                break;
            case 17512:
            default:
                hm4Var = new cm4(str);
                break;
            case 17513:
                hm4Var = new hm4(str);
                break;
            case 17514:
                hm4Var = new ikd(str);
                break;
        }
        taskCompletionSource.setException(hm4Var);
    }

    @Override // rtb
    public final void c(w55 w55Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        rkd rkdVar = (rkd) ((sld) w55Var).k();
        k83 k83Var = new k83(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = wvd.a;
        obtain.writeStrongBinder(k83Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            rkdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
