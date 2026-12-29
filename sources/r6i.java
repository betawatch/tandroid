// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class r6i implements j6i {
    public final ArrayList a;

    public r6i(Context context, e6i e6iVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        e6iVar.getClass();
        arrayList.add(new o7i(context, e6iVar));
    }

    @Override // j6i
    public final void a(ul9 ul9Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((j6i) obj).a(ul9Var);
        }
    }
}
