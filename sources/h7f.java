// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class h7f implements x7f {
    public final ArrayList a;

    public h7f(Context context, p6f p6fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        p6fVar.getClass();
        arrayList.add(new b9f(context, p6fVar));
    }

    @Override // x7f
    public final void a(px pxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((x7f) obj).a(pxVar);
        }
    }
}
