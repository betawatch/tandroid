// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class skd implements et2, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ skd(we1 we1Var) {
        this.a = (byte) 3;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 0:
                return new hn7((byte) 0);
            default:
                Set<wi9> H = mo2Var.H(wi9.class);
                xi9 xi9Var = new xi9();
                xi9Var.a = new HashMap();
                for (wi9 wi9Var : H) {
                    HashMap hashMap = (HashMap) xi9Var.a;
                    wi9Var.getClass();
                    hashMap.put(i83.class, wi9Var.a);
                }
                return xi9Var;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        hff.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public /* synthetic */ skd(byte b) {
        this.a = b;
    }
}
