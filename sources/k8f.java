// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class k8f implements c8f {
    public final ArrayList a;

    public k8f(Context context, y7f y7fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        y7fVar.getClass();
        arrayList.add(new h9f(context, y7fVar));
    }

    @Override // c8f
    public final void a(qkc qkcVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((c8f) obj).a(qkcVar);
        }
    }
}
