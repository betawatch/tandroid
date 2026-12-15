// default package

import android.content.ComponentName;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class m27 {
    public final g27 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final yl4 d;
    public ds4 e;

    public m27(g27 g27Var, boolean z) {
        this.a = g27Var;
        this.d = (yl4) g27Var.d;
        this.c = z;
    }

    public final n27 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            n27 n27Var = (n27) obj;
            if (n27Var.b.equals(str)) {
                return n27Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
