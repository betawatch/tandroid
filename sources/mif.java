// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class mif implements lif, qs2, OnSuccessListener, OnFailureListener {
    public static mif b;
    public final /* synthetic */ byte a;

    public /* synthetic */ mif(ze1 ze1Var) {
        this.a = (byte) 4;
    }

    @Override // lif
    public hif M0(Class cls, a43 a43Var) {
        a43Var.getClass();
        return a(cls);
    }

    public hif a(Class cls) {
        return tth.a(cls);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        b7i.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                return new lo7();
            default:
                return new vj9(vn2Var.K(uj9.class));
        }
    }

    @Override // lif
    public final hif r1(fk2 fk2Var, a43 a43Var) {
        a43Var.getClass();
        Class a = fk2Var.a();
        a.getClass();
        return M0(a, a43Var);
    }

    public /* synthetic */ mif(byte b2) {
        this.a = b2;
    }
}
