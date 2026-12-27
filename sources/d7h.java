// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d7h implements t7h {
    public final ArrayList a;

    public d7h(Context context, m6h m6hVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        m6hVar.getClass();
        arrayList.add(new y8h(context, m6hVar));
    }

    @Override // t7h
    public final void a(rz rzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((t7h) obj).a(rzVar);
        }
    }
}
