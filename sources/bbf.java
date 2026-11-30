// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bbf implements lbf {
    public final ArrayList a;

    public bbf(Context context, vaf vafVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        vafVar.getClass();
        arrayList.add(new ecf(context, vafVar));
    }

    @Override // lbf
    public final void a(qx qxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lbf) obj).a(qxVar);
        }
    }
}
