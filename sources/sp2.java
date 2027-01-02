// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class sp2 implements ot9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ot9
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                up2 up2Var = ((aq2) obj).x;
                up2Var.getClass();
                HashMap hashMap = up2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(up2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) up2Var.g.clone());
                return bundle;
            case 1:
                vp4 vp4Var = (vp4) obj;
                while (vp4.u(vp4Var.t())) {
                }
                vp4Var.O.e(h46.ON_STOP);
                return new Bundle();
            case 2:
                return ((uq4) obj).Y();
            default:
                return it9.a((it9) obj);
        }
    }
}
