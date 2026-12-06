// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kmf extends orb implements nh0 {
    public TaskCompletionSource d;
    public final /* synthetic */ jud[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kmf(jud[] judVarArr) {
        super(null, false, 9004);
        this.e = judVarArr;
    }

    @Override // nh0
    public final void a(kl9 kl9Var) {
        Exception pl4Var;
        Status status = (Status) kl9Var;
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
                pl4Var = new pl4(str);
                break;
            case 17511:
                pl4Var = new pl4(str);
                break;
            case 17512:
            default:
                pl4Var = new kl4(str);
                break;
            case 17513:
                pl4Var = new pl4(str);
                break;
            case 17514:
                pl4Var = new did(str);
                break;
        }
        taskCompletionSource.setException(pl4Var);
    }

    @Override // orb
    public final void c(c45 c45Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        mid midVar = (mid) ((njd) c45Var).k();
        s73 s73Var = new s73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = ttd.a;
        obtain.writeStrongBinder(s73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            midVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
