// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class emf extends hrb implements jh0 {
    public TaskCompletionSource d;
    public final /* synthetic */ eud[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emf(eud[] eudVarArr) {
        super(null, false, 9004);
        this.e = eudVarArr;
    }

    @Override // jh0
    public final void a(zk9 zk9Var) {
        Exception nl4Var;
        Status status = (Status) zk9Var;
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
                nl4Var = new nl4(str);
                break;
            case 17511:
                nl4Var = new nl4(str);
                break;
            case 17512:
            default:
                nl4Var = new il4(str);
                break;
            case 17513:
                nl4Var = new nl4(str);
                break;
            case 17514:
                nl4Var = new xhd(str);
                break;
        }
        taskCompletionSource.setException(nl4Var);
    }

    @Override // hrb
    public final void c(w35 w35Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        gid gidVar = (gid) ((hjd) w35Var).k();
        o73 o73Var = new o73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = otd.a;
        obtain.writeStrongBinder(o73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            gidVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
