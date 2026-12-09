// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dnf extends jsb implements th0 {
    public TaskCompletionSource d;
    public final /* synthetic */ bvd[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnf(bvd[] bvdVarArr) {
        super(null, false, 9004);
        this.e = bvdVarArr;
    }

    @Override // th0
    public final void a(em9 em9Var) {
        Exception tl4Var;
        Status status = (Status) em9Var;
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
                tl4Var = new tl4(str);
                break;
            case 17511:
                tl4Var = new tl4(str);
                break;
            case 17512:
            default:
                tl4Var = new ol4(str);
                break;
            case 17513:
                tl4Var = new tl4(str);
                break;
            case 17514:
                tl4Var = new wid(str);
                break;
        }
        taskCompletionSource.setException(tl4Var);
    }

    @Override // jsb
    public final void c(h55 h55Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        fjd fjdVar = (fjd) ((gkd) h55Var).k();
        y73 y73Var = new y73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = lud.a;
        obtain.writeStrongBinder(y73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            fjdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
