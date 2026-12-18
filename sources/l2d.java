// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class l2d implements k2d, ju2, OnSuccessListener, OnFailureListener {
    public static l2d b;
    public final /* synthetic */ byte a;

    public /* synthetic */ l2d(nf1 nf1Var) {
        this.a = (byte) 4;
    }

    public h2d a(Class cls) {
        return mdf.a(cls);
    }

    @Override // k2d
    public h2d n(Class cls, b63 b63Var) {
        b63Var.getClass();
        return a(cls);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        oqf.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override // k2d
    public final h2d q(xl2 xl2Var, b63 b63Var) {
        b63Var.getClass();
        Class a = xl2Var.a();
        a.getClass();
        return n(a, b63Var);
    }

    @Override // ju2
    public final Object x(pp2 pp2Var) {
        switch (this.a) {
            case 1:
                return new bt7();
            default:
                return new wp9(pp2Var.H(vp9.class));
        }
    }

    public /* synthetic */ l2d(byte b2) {
        this.a = b2;
    }
}
