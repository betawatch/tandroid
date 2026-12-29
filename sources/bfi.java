// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bfi extends uhe implements ki0 {
    public TaskCompletionSource d;
    public final /* synthetic */ fng[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bfi(fng[] fngVarArr) {
        super(null, false, 9004);
        this.e = fngVarArr;
    }

    @Override // ki0
    public final void a(do9 do9Var) {
        Exception fn4Var;
        Status status = (Status) do9Var;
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
                fn4Var = new fn4(str);
                break;
            case 17511:
                fn4Var = new fn4(str);
                break;
            case 17512:
            default:
                fn4Var = new an4(str);
                break;
            case 17513:
                fn4Var = new fn4(str);
                break;
            case 17514:
                fn4Var = new ebg(str);
                break;
        }
        taskCompletionSource.setException(fn4Var);
    }

    @Override // uhe
    public final void c(q75 q75Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        mbg mbgVar = (mbg) ((lcg) q75Var).k();
        n73 n73Var = new n73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = pmg.a;
        obtain.writeStrongBinder(n73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            mbgVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
