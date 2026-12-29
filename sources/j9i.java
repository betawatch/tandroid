// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j9i implements t9i {
    public final ArrayList a;

    public j9i(Context context, c9i c9iVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        c9iVar.getClass();
        arrayList.add(new lai(context, c9iVar));
    }

    @Override // t9i
    public final void a(cz czVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((t9i) obj).a(czVar);
        }
    }
}
