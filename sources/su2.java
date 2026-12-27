// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class su2 implements pba {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ su2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pba
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                uu2 uu2Var = ((av2) obj).x;
                uu2Var.getClass();
                HashMap hashMap = uu2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(uu2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) uu2Var.g.clone());
                return bundle;
            case 1:
                by4 by4Var = (by4) obj;
                while (by4.u(by4Var.t())) {
                }
                by4Var.O.e(vf6.ON_STOP);
                return new Bundle();
            case 2:
                return ((bz4) obj).Y();
            default:
                return jba.a((jba) obj);
        }
    }
}
