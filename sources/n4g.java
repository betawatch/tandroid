// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class n4g implements m4g {
    public final ArrayList a;

    public n4g(Context context, g4g g4gVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        g4gVar.getClass();
        arrayList.add(new x4g(context, g4gVar));
    }

    @Override // m4g
    public final void a(ty tyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((m4g) obj).a(tyVar);
        }
    }
}
