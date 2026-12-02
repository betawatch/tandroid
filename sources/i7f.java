// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class i7f implements y7f {
    public final ArrayList a;

    public i7f(Context context, q6f q6fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        q6fVar.getClass();
        arrayList.add(new c9f(context, q6fVar));
    }

    @Override // y7f
    public final void a(px pxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((y7f) obj).a(pxVar);
        }
    }
}
