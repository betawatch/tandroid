// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class otf implements ytf {
    public final ArrayList a;

    public otf(Context context, htf htfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        htfVar.getClass();
        arrayList.add(new ruf(context, htfVar));
    }

    @Override // ytf
    public final void a(ty tyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ytf) obj).a(tyVar);
        }
    }
}
