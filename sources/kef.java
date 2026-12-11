// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kef implements def {
    public final ArrayList a;

    public kef(Context context, ydf ydfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ydfVar.getClass();
        arrayList.add(new hff(context, ydfVar));
    }

    @Override // def
    public final void a(qec qecVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((def) obj).a(qecVar);
        }
    }
}
