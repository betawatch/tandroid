// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class baf implements saf {
    public final ArrayList a;

    public baf(Context context, j9f j9fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        j9fVar.getClass();
        arrayList.add(new wbf(context, j9fVar));
    }

    @Override // saf
    public final void a(jy jyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((saf) obj).a(jyVar);
        }
    }
}
