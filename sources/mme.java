// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class mme implements lme, dv2, OnSuccessListener, OnFailureListener {
    public static mme b;
    public final /* synthetic */ byte a;

    public /* synthetic */ mme(gg1 gg1Var) {
        this.a = (byte) 4;
    }

    public ime a(Class cls) {
        return wxg.a(cls);
    }

    @Override // lme
    public ime o(Class cls, w63 w63Var) {
        w63Var.getClass();
        return a(cls);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        zah.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override // lme
    public final ime s(rm2 rm2Var, w63 w63Var) {
        w63Var.getClass();
        Class a = rm2Var.a();
        a.getClass();
        return o(a, w63Var);
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        switch (this.a) {
            case 1:
                return new vt7();
            default:
                return new jq9(iq2Var.G(iq9.class));
        }
    }

    public /* synthetic */ mme(byte b2) {
        this.a = b2;
    }
}
