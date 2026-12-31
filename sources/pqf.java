// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class pqf implements oqf, ar2, OnSuccessListener, OnFailureListener {
    public static pqf b;
    public final /* synthetic */ byte a;

    public /* synthetic */ pqf(ke1 ke1Var) {
        this.a = (byte) 4;
    }

    @Override // oqf
    public final kqf I(ti2 ti2Var, m23 m23Var) {
        m23Var.getClass();
        Class a = ti2Var.a();
        a.getClass();
        return y(a, m23Var);
    }

    public kqf a(Class cls) {
        return x1i.a(cls);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ofi.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        switch (this.a) {
            case 1:
                return new fk7((byte) 0);
            default:
                return new le9(hm2Var.M(ke9.class));
        }
    }

    @Override // oqf
    public kqf y(Class cls, m23 m23Var) {
        m23Var.getClass();
        return a(cls);
    }

    public /* synthetic */ pqf(byte b2) {
        this.a = b2;
    }
}
