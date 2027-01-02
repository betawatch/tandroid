// default package

import android.content.ComponentName;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class px6 {
    public final ix6 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final se3 d;
    public ro4 e;

    public px6(ix6 ix6Var, boolean z) {
        this.a = ix6Var;
        this.d = (se3) ix6Var.d;
        this.c = z;
    }

    public final qx6 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qx6 qx6Var = (qx6) obj;
            if (qx6Var.b.equals(str)) {
                return qx6Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
