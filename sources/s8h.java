// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s8h implements i9h {
    public final ArrayList a;

    public s8h(Context context, b8h b8hVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        b8hVar.getClass();
        arrayList.add(new nah(context, b8hVar));
    }

    @Override // i9h
    public final void a(rz rzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((i9h) obj).a(rzVar);
        }
    }
}
