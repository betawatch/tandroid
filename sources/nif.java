// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nif extends unb implements kg0 {
    public TaskCompletionSource d;
    public final /* synthetic */ lqd[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nif(lqd[] lqdVarArr) {
        super(null, false, 9004);
        this.e = lqdVarArr;
    }

    @Override // kg0
    public final void a(zh9 zh9Var) {
        Exception nj4Var;
        Status status = (Status) zh9Var;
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
                nj4Var = new nj4(str);
                break;
            case 17511:
                nj4Var = new nj4(str);
                break;
            case 17512:
            default:
                nj4Var = new ij4(str);
                break;
            case 17513:
                nj4Var = new nj4(str);
                break;
            case 17514:
                nj4Var = new ged(str);
                break;
        }
        taskCompletionSource.setException(nj4Var);
    }

    @Override // unb
    public final void c(v15 v15Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        ped pedVar = (ped) ((qfd) v15Var).k();
        a63 a63Var = new a63(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = vpd.a;
        obtain.writeStrongBinder(a63Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            pedVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
