// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class cs2 implements w0a {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cs2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // w0a
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                es2 es2Var = ((ks2) obj).x;
                es2Var.getClass();
                HashMap hashMap = es2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(es2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) es2Var.g.clone());
                return bundle;
            case 1:
                ns4 ns4Var = (ns4) obj;
                while (ns4.v(ns4Var.t())) {
                }
                ns4Var.L.e(k76.ON_STOP);
                return new Bundle();
            case 2:
                return ((pt4) obj).Y();
            default:
                return q0a.a((q0a) obj);
        }
    }
}
