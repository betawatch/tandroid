// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class jkd implements et2, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ jkd(we1 we1Var) {
        this.a = (byte) 3;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 0:
                return new en7((byte) 0);
            default:
                Set<ti9> H = mo2Var.H(ti9.class);
                ui9 ui9Var = new ui9();
                ui9Var.a = new HashMap();
                for (ti9 ti9Var : H) {
                    HashMap hashMap = (HashMap) ui9Var.a;
                    ti9Var.getClass();
                    hashMap.put(i83.class, ti9Var.a);
                }
                return ui9Var;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        xef.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public /* synthetic */ jkd(byte b) {
        this.a = b;
    }
}
