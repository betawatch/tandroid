// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class chf implements mhf {
    public final ArrayList a;

    public chf(Context context, vgf vgfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        vgfVar.getClass();
        arrayList.add(new eif(context, vgfVar));
    }

    @Override // mhf
    public final void a(ny nyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mhf) obj).a(nyVar);
        }
    }
}
