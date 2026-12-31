// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nmi extends xqe implements ei0 {
    public TaskCompletionSource d;
    public final /* synthetic */ uug[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nmi(uug[] uugVarArr) {
        super(null, false, 9004);
        this.e = uugVarArr;
    }

    @Override // ei0
    public final void a(qi9 qi9Var) {
        Exception sk4Var;
        Status status = (Status) qi9Var;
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
                sk4Var = new sk4(str);
                break;
            case 17511:
                sk4Var = new sk4(str);
                break;
            case 17512:
            default:
                sk4Var = new nk4(str);
                break;
            case 17513:
                sk4Var = new sk4(str);
                break;
            case 17514:
                sk4Var = new uig(str);
                break;
        }
        taskCompletionSource.setException(sk4Var);
    }

    @Override // xqe
    public final void c(w45 w45Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        cjg cjgVar = (cjg) ((akg) w45Var).k();
        x53 x53Var = new x53(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = eug.a;
        obtain.writeStrongBinder(x53Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            cjgVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
