// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ukd implements et2, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ ukd(we1 we1Var) {
        this.a = (byte) 3;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 0:
                return new in7((byte) 0);
            default:
                Set<xi9> H = mo2Var.H(xi9.class);
                yi9 yi9Var = new yi9();
                yi9Var.a = new HashMap();
                for (xi9 xi9Var : H) {
                    HashMap hashMap = (HashMap) yi9Var.a;
                    xi9Var.getClass();
                    hashMap.put(i83.class, xi9Var.a);
                }
                return yi9Var;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        jff.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public /* synthetic */ ukd(byte b) {
        this.a = b;
    }
}
