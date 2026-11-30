// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class qq2 implements dw9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dw9
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                sq2 sq2Var = ((yq2) obj).x;
                sq2Var.getClass();
                HashMap hashMap = sq2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(sq2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) sq2Var.g.clone());
                return bundle;
            case 1:
                hq4 hq4Var = (hq4) obj;
                while (hq4.v(hq4Var.u())) {
                }
                hq4Var.L.e(a46.ON_STOP);
                return new Bundle();
            case 2:
                return ((hr4) obj).Y();
            default:
                return xv9.a((xv9) obj);
        }
    }
}
