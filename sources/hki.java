// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hki implements gki {
    public final ArrayList a;

    public hki(Context context, aki akiVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        akiVar.getClass();
        arrayList.add(new rki(context, akiVar));
    }

    @Override // gki
    public final void a(cz czVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gki) obj).a(czVar);
        }
    }
}
