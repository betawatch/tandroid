// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class gs2 implements i1a {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gs2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // i1a
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                is2 is2Var = ((os2) obj).x;
                is2Var.getClass();
                HashMap hashMap = is2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(is2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) is2Var.g.clone());
                return bundle;
            case 1:
                rs4 rs4Var = (rs4) obj;
                while (rs4.v(rs4Var.s())) {
                }
                rs4Var.L.e(p86.ON_STOP);
                return new Bundle();
            case 2:
                return ((st4) obj).Y();
            default:
                return c1a.a((c1a) obj);
        }
    }
}
