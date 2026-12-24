// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class qs2 implements o4a {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qs2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // o4a
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                ss2 ss2Var = ((ys2) obj).x;
                ss2Var.getClass();
                HashMap hashMap = ss2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(ss2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) ss2Var.g.clone());
                return bundle;
            case 1:
                ht4 ht4Var = (ht4) obj;
                while (ht4.v(ht4Var.u())) {
                }
                ht4Var.L.e(ca6.ON_STOP);
                return new Bundle();
            case 2:
                return ((hu4) obj).Y();
            default:
                return i4a.a((i4a) obj);
        }
    }
}
