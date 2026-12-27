// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qch implements ich {
    public final ArrayList a;

    public qch(Context context, dch dchVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        dchVar.getClass();
        arrayList.add(new mdh(context, dchVar));
    }

    @Override // ich
    public final void a(l8b l8bVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ich) obj).a(l8bVar);
        }
    }
}
