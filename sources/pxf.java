// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pxf implements oxf {
    public final ArrayList a;

    public pxf(Context context, ixf ixfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ixfVar.getClass();
        arrayList.add(new zxf(context, ixfVar));
    }

    @Override // oxf
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oxf) obj).a(oyVar);
        }
    }
}
