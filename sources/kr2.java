// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class kr2 implements ny9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ny9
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
                jr4 jr4Var = (jr4) obj;
                while (jr4.v(jr4Var.u())) {
                }
                jr4Var.L.e(b66.ON_STOP);
                return new Bundle();
            case 2:
                return ((js4) obj).Y();
            default:
                return hy9.a((hy9) obj);
        }
    }
}
