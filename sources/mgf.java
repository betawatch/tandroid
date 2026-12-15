// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mgf implements fgf {
    public final ArrayList a;

    public mgf(Context context, agf agfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        agfVar.getClass();
        arrayList.add(new jhf(context, agfVar));
    }

    @Override // fgf
    public final void a(qgc qgcVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fgf) obj).a(qgcVar);
        }
    }
}
