// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class snf implements rnf {
    public final ArrayList a;

    public snf(Context context, lnf lnfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        lnfVar.getClass();
        arrayList.add(new cof(context, lnfVar));
    }

    @Override // rnf
    public final void a(qx qxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rnf) obj).a(qxVar);
        }
    }
}
