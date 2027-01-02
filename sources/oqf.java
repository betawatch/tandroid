// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class oqf implements nqf, eq2, OnSuccessListener, OnFailureListener {
    public static oqf b;
    public final /* synthetic */ byte a;

    public /* synthetic */ oqf(ee1 ee1Var) {
        this.a = (byte) 4;
    }

    @Override // nqf
    public final jqf B(xh2 xh2Var, i13 i13Var) {
        i13Var.getClass();
        Class a = xh2Var.a();
        a.getClass();
        return t(a, i13Var);
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        switch (this.a) {
            case 1:
                return new qh7((byte) 0);
            default:
                return new sa9(ll2Var.K(ra9.class));
        }
    }

    public jqf a(Class cls) {
        return y1i.a(cls);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ihi.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override // nqf
    public jqf t(Class cls, i13 i13Var) {
        i13Var.getClass();
        return a(cls);
    }

    public /* synthetic */ oqf(byte b2) {
        this.a = b2;
    }
}
