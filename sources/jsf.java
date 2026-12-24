// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jsf extends lwb implements uh0 {
    public TaskCompletionSource d;
    public final /* synthetic */ l0e[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jsf(l0e[] l0eVarArr) {
        super(null, false, 9004);
        this.e = l0eVarArr;
    }

    @Override // uh0
    public final void a(cp9 cp9Var) {
        Exception em4Var;
        Status status = (Status) cp9Var;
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
                em4Var = new em4(str);
                break;
            case 17511:
                em4Var = new em4(str);
                break;
            case 17512:
            default:
                em4Var = new zl4(str);
                break;
            case 17513:
                em4Var = new em4(str);
                break;
            case 17514:
                em4Var = new dod(str);
                break;
        }
        taskCompletionSource.setException(em4Var);
    }

    @Override // lwb
    public final void c(k65 k65Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        mod modVar = (mod) ((npd) k65Var).k();
        f83 f83Var = new f83(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = uzd.a;
        obtain.writeStrongBinder(f83Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            modVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
