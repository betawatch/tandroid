// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class pef implements oef, ps2, OnSuccessListener, OnFailureListener {
    public static pef b;
    public final /* synthetic */ byte a;

    public /* synthetic */ pef(ye1 ye1Var) {
        this.a = (byte) 4;
    }

    @Override // oef
    public kef L0(Class cls, z33 z33Var) {
        z33Var.getClass();
        return a(cls);
    }

    public kef a(Class cls) {
        return zph.a(cls);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        j3i.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override // oef
    public final kef q1(ek2 ek2Var, z33 z33Var) {
        z33Var.getClass();
        Class a = ek2Var.a();
        a.getClass();
        return L0(a, z33Var);
    }

    @Override // ps2
    public final Object r0(un2 un2Var) {
        switch (this.a) {
            case 1:
                return new gn7();
            default:
                return new di9(un2Var.K(ci9.class));
        }
    }

    public /* synthetic */ pef(byte b2) {
        this.a = b2;
    }
}
