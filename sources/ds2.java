// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ds2 implements z1a {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ds2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // z1a
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                fs2 fs2Var = ((ls2) obj).x;
                fs2Var.getClass();
                HashMap hashMap = fs2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(fs2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) fs2Var.g.clone());
                return bundle;
            case 1:
                cu4 cu4Var = (cu4) obj;
                while (cu4.u(cu4Var.s())) {
                }
                cu4Var.O.e(t96.ON_STOP);
                return new Bundle();
            case 2:
                return ((bv4) obj).Y();
            default:
                return t1a.a((t1a) obj);
        }
    }
}
