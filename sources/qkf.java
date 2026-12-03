// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qkf extends upb implements ih0 {
    public TaskCompletionSource d;
    public final /* synthetic */ psd[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qkf(psd[] psdVarArr) {
        super(null, false, 9004);
        this.e = psdVarArr;
    }

    @Override // ih0
    public final void a(tj9 tj9Var) {
        Exception dl4Var;
        Status status = (Status) tj9Var;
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
                dl4Var = new dl4(str);
                break;
            case 17511:
                dl4Var = new dl4(str);
                break;
            case 17512:
            default:
                dl4Var = new yk4(str);
                break;
            case 17513:
                dl4Var = new dl4(str);
                break;
            case 17514:
                dl4Var = new jgd(str);
                break;
        }
        taskCompletionSource.setException(dl4Var);
    }

    @Override // upb
    public final void c(n35 n35Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        sgd sgdVar = (sgd) ((thd) n35Var).k();
        o73 o73Var = new o73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = zrd.a;
        obtain.writeStrongBinder(o73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            sgdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
