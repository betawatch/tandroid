// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class boe implements aoe, ev2, OnSuccessListener, OnFailureListener {
    public static boe b;
    public final /* synthetic */ byte a;

    public /* synthetic */ boe(hg1 hg1Var) {
        this.a = (byte) 4;
    }

    public xne a(Class cls) {
        return izg.a(cls);
    }

    @Override // aoe
    public xne o(Class cls, x63 x63Var) {
        x63Var.getClass();
        return a(cls);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        nch.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override // aoe
    public final xne s(sm2 sm2Var, x63 x63Var) {
        x63Var.getClass();
        Class a = sm2Var.a();
        a.getClass();
        return o(a, x63Var);
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        switch (this.a) {
            case 1:
                return new ju7();
            default:
                return new ir9(jq2Var.G(hr9.class));
        }
    }

    public /* synthetic */ boe(byte b2) {
        this.a = b2;
    }
}
