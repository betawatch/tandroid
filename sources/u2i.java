// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u2i implements k3i {
    public final ArrayList a;

    public u2i(Context context, b2i b2iVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        b2iVar.getClass();
        arrayList.add(new o4i(context, b2iVar));
    }

    @Override // k3i
    public final void a(cz czVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((k3i) obj).a(czVar);
        }
    }
}
