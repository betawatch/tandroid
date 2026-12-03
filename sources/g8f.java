// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class g8f implements x8f {
    public final ArrayList a;

    public g8f(Context context, o7f o7fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        o7fVar.getClass();
        arrayList.add(new baf(context, o7fVar));
    }

    @Override // x8f
    public final void a(dy dyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((x8f) obj).a(dyVar);
        }
    }
}
