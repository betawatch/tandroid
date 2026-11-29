// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class nr2 implements nw9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nw9
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                pr2 pr2Var = ((vr2) obj).x;
                pr2Var.getClass();
                HashMap hashMap = pr2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(pr2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) pr2Var.g.clone());
                return bundle;
            case 1:
                mq4 mq4Var = (mq4) obj;
                while (mq4.v(mq4Var.u())) {
                }
                mq4Var.L.e(v46.ON_STOP);
                return new Bundle();
            case 2:
                return ((mr4) obj).Y();
            default:
                return hw9.a((hw9) obj);
        }
    }
}
