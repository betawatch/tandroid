// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bpf extends eub implements uh0 {
    public TaskCompletionSource d;
    public final /* synthetic */ axd[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bpf(axd[] axdVarArr) {
        super(null, false, 9004);
        this.e = axdVarArr;
    }

    @Override // uh0
    public final void a(gn9 gn9Var) {
        Exception km4Var;
        Status status = (Status) gn9Var;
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
                km4Var = new km4(str);
                break;
            case 17511:
                km4Var = new km4(str);
                break;
            case 17512:
            default:
                km4Var = new fm4(str);
                break;
            case 17513:
                km4Var = new km4(str);
                break;
            case 17514:
                km4Var = new vkd(str);
                break;
        }
        taskCompletionSource.setException(km4Var);
    }

    @Override // eub
    public final void c(b65 b65Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        eld eldVar = (eld) ((fmd) b65Var).k();
        k83 k83Var = new k83(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = kwd.a;
        obtain.writeStrongBinder(k83Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            eldVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
