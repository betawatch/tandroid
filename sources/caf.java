// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class caf implements u9f {
    public final ArrayList a;

    public caf(Context context, q9f q9fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        q9fVar.getClass();
        arrayList.add(new zaf(context, q9fVar));
    }

    @Override // u9f
    public final void a(ylc ylcVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((u9f) obj).a(ylcVar);
        }
    }
}
