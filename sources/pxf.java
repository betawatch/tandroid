// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
