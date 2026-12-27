// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ljh extends cmd implements dj0 {
    public TaskCompletionSource d;
    public final /* synthetic */ orf[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ljh(orf[] orfVarArr) {
        super(null, false, 9004);
        this.e = orfVarArr;
    }

    @Override // dj0
    public final void a(ru9 ru9Var) {
        Exception yq4Var;
        Status status = (Status) ru9Var;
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
                yq4Var = new yq4(str);
                break;
            case 17511:
                yq4Var = new yq4(str);
                break;
            case 17512:
            default:
                yq4Var = new tq4(str);
                break;
            case 17513:
                yq4Var = new yq4(str);
                break;
            case 17514:
                yq4Var = new pff(str);
                break;
        }
        taskCompletionSource.setException(yq4Var);
    }

    @Override // cmd
    public final void c(rb5 rb5Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        xff xffVar = (xff) ((vgf) rb5Var).k();
        ha3 ha3Var = new ha3(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = yqf.a;
        obtain.writeStrongBinder(ha3Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            xffVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
