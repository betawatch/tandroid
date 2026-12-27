// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class roh implements poh {
    public final ArrayList a;

    public roh(Context context, joh johVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        johVar.getClass();
        arrayList.add(new bph(context, johVar));
    }

    @Override // poh
    public final void a(rz rzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((poh) obj).a(rzVar);
        }
    }
}
