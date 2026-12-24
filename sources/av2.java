// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class av2 implements xba {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ av2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xba
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                cv2 cv2Var = ((iv2) obj).x;
                cv2Var.getClass();
                HashMap hashMap = cv2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(cv2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) cv2Var.g.clone());
                return bundle;
            case 1:
                hy4 hy4Var = (hy4) obj;
                while (hy4.u(hy4Var.s())) {
                }
                hy4Var.O.e(dg6.ON_STOP);
                return new Bundle();
            case 2:
                return ((hz4) obj).Y();
            default:
                return rba.a((rba) obj);
        }
    }
}
