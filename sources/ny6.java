// default package

import android.content.ComponentName;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ny6 {
    public final hy6 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final yj3 d;
    public ip4 e;

    public ny6(hy6 hy6Var, boolean z) {
        this.a = hy6Var;
        this.d = (yj3) hy6Var.d;
        this.c = z;
    }

    public final oy6 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oy6 oy6Var = (oy6) obj;
            if (oy6Var.b.equals(str)) {
                return oy6Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
