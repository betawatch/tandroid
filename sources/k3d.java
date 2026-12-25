// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class k3d implements j3d, kv2, OnSuccessListener, OnFailureListener {
    public static k3d b;
    public final /* synthetic */ byte a;

    public /* synthetic */ k3d(lg1 lg1Var) {
        this.a = (byte) 4;
    }

    public g3d a(Class cls) {
        return tef.a(cls);
    }

    @Override // j3d
    public g3d h(Class cls, d73 d73Var) {
        d73Var.getClass();
        return a(cls);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        urf.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override // j3d
    public final g3d t(ym2 ym2Var, d73 d73Var) {
        d73Var.getClass();
        Class a = ym2Var.a();
        a.getClass();
        return h(a, d73Var);
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 1:
                return new zt7();
            default:
                return new oq9(pq2Var.H(nq9.class));
        }
    }

    public /* synthetic */ k3d(byte b2) {
        this.a = b2;
    }
}
