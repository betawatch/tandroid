// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class maf implements dbf {
    public final ArrayList a;

    public maf(Context context, u9f u9fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        u9fVar.getClass();
        arrayList.add(new hcf(context, u9fVar));
    }

    @Override // dbf
    public final void a(ny nyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dbf) obj).a(nyVar);
        }
    }
}
