// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class f6f implements v6f {
    public final ArrayList a;

    public f6f(Context context, n5f n5fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        n5fVar.getClass();
        arrayList.add(new z7f(context, n5fVar));
    }

    @Override // v6f
    public final void a(qx qxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((v6f) obj).a(qxVar);
        }
    }
}
