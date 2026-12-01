// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pjf extends apb implements vg0 {
    public TaskCompletionSource d;
    public final /* synthetic */ ord[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pjf(ord[] ordVarArr) {
        super(null, false, 9004);
        this.e = ordVarArr;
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
                jk4Var = new jfd(str);
                break;
        }
        taskCompletionSource.setException(jk4Var);
    }

    @Override // apb
    public final void c(t25 t25Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        sfd sfdVar = (sfd) ((tgd) t25Var).k();
        v63 v63Var = new v63(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = yqd.a;
        obtain.writeStrongBinder(v63Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            sfdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
