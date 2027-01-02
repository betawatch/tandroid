// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hmi extends cre implements di0 {
    public TaskCompletionSource d;
    public final /* synthetic */ nug[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hmi(nug[] nugVarArr) {
        super(null, false, 9004);
        this.e = nugVarArr;
    }

    @Override // di0
    public final void a(ve9 ve9Var) {
        Exception yi4Var;
        Status status = (Status) ve9Var;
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
                yi4Var = new yi4(str);
                break;
            case 17511:
                yi4Var = new yi4(str);
                break;
            case 17512:
            default:
                yi4Var = new ti4(str);
                break;
            case 17513:
                yi4Var = new yi4(str);
                break;
            case 17514:
                yi4Var = new oig(str);
                break;
        }
        taskCompletionSource.setException(yi4Var);
    }

    @Override // cre
    public final void c(a35 a35Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        wig wigVar = (wig) ((ujg) a35Var).k();
        t43 t43Var = new t43(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = xtg.a;
        obtain.writeStrongBinder(t43Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            wigVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
