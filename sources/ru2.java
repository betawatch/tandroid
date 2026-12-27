// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ru2 implements qaa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ru2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qaa
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                tu2 tu2Var = ((zu2) obj).x;
                tu2Var.getClass();
                HashMap hashMap = tu2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(tu2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) tu2Var.g.clone());
                return bundle;
            case 1:
                ay4 ay4Var = (ay4) obj;
                while (ay4.u(ay4Var.t())) {
                }
                ay4Var.O.e(tf6.ON_STOP);
                return new Bundle();
            case 2:
                return ((az4) obj).Y();
            default:
                return kaa.a((kaa) obj);
        }
    }
}
