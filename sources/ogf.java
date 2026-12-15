// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ogf implements hgf {
    public final ArrayList a;

    public ogf(Context context, cgf cgfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        cgfVar.getClass();
        arrayList.add(new lhf(context, cgfVar));
    }

    @Override // hgf
    public final void a(sgc sgcVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hgf) obj).a(sgcVar);
        }
    }
}
