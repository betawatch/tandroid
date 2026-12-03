// default package

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class pkf extends upb implements jh0 {
    public TaskCompletionSource d;
    public final /* synthetic */ osd[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pkf(osd[] osdVarArr) {
        super(null, false, 9004);
        this.e = osdVarArr;
    }

    @Override // jh0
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
                dl4Var = new igd(str);
                break;
        }
        taskCompletionSource.setException(dl4Var);
    }

    @Override // upb
    public final void c(o35 o35Var, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        rgd rgdVar = (rgd) ((shd) o35Var).k();
        p73 p73Var = new p73(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = yrd.a;
        obtain.writeStrongBinder(p73Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            rgdVar.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
