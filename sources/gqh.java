// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gqh implements eqh {
    public final ArrayList a;

    public gqh(Context context, yph yphVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        yphVar.getClass();
        arrayList.add(new qqh(context, yphVar));
    }

    @Override // eqh
    public final void a(rz rzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((eqh) obj).a(rzVar);
        }
    }
}
