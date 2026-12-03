// default package

import android.content.ComponentName;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class f07 {
    public final yz6 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final gj4 d;
    public yq4 e;

    public f07(yz6 yz6Var, boolean z) {
        this.a = yz6Var;
        this.d = (gj4) yz6Var.d;
        this.c = z;
    }

    public final g07 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g07 g07Var = (g07) obj;
            if (g07Var.b.equals(str)) {
                return g07Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
