// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ecf implements wbf {
    public final ArrayList a;

    public ecf(Context context, sbf sbfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        sbfVar.getClass();
        arrayList.add(new bdf(context, sbfVar));
    }

    @Override // wbf
    public final void a(pib pibVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wbf) obj).a(pibVar);
        }
    }
}
