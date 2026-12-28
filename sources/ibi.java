// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ibi extends yee implements ki0 {
    public TaskCompletionSource d;
    public final /* synthetic */ ljg[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ibi(ljg[] ljgVarArr) {
        super(null, false, 9004);
        this.e = ljgVarArr;
    }

    @Override // ki0
    public final void a(km9 km9Var) {
        Exception en4Var;
        Status status = (Status) km9Var;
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
                en4Var = new en4(str);
                break;
            case 17511:
                en4Var = new en4(str);
                break;
            case 17512:
            default:
                en4Var = new zm4(str);
                break;
            case 17513:
                en4Var = new en4(str);
                break;
            case 17514:
                en4Var = new k7g(str);
                break;
        }
        taskCompletionSource.setException(en4Var);
    }

    @Override // yee
    public final void c(p75 p75Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        s7g s7gVar = (s7g) ((r8g) p75Var).k();
        m73 m73Var = new m73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = vig.a;
        obtain.writeStrongBinder(m73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            s7gVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
