// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hhf extends ymb implements lh0 {
    public TaskCompletionSource d;
    public final /* synthetic */ fpd[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hhf(fpd[] fpdVarArr) {
        super(null, false, 9004);
        this.e = fpdVarArr;
    }

    @Override // lh0
    public final void a(ch9 ch9Var) {
        Exception pj4Var;
        Status status = (Status) ch9Var;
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
                pj4Var = new pj4(str);
                break;
            case 17511:
                pj4Var = new pj4(str);
                break;
            case 17512:
            default:
                pj4Var = new kj4(str);
                break;
            case 17513:
                pj4Var = new pj4(str);
                break;
            case 17514:
                pj4Var = new add(str);
                break;
        }
        taskCompletionSource.setException(pj4Var);
    }

    @Override // ymb
    public final void c(w15 w15Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        jdd jddVar = (jdd) ((ked) w15Var).k();
        w63 w63Var = new w63(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = pod.a;
        obtain.writeStrongBinder(w63Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            jddVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
