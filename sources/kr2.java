// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class kr2 implements oy9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oy9
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                mr2 mr2Var = ((sr2) obj).x;
                mr2Var.getClass();
                HashMap hashMap = mr2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(mr2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) mr2Var.g.clone());
                return bundle;
            case 1:
                ir4 ir4Var = (ir4) obj;
                while (ir4.v(ir4Var.u())) {
                }
                ir4Var.L.e(a66.ON_STOP);
                return new Bundle();
            case 2:
                return ((is4) obj).Y();
            default:
                return iy9.a((iy9) obj);
        }
    }
}
