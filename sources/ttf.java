// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ttf implements stf {
    public final ArrayList a;

    public ttf(Context context, mtf mtfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        mtfVar.getClass();
        arrayList.add(new duf(context, mtfVar));
    }

    @Override // stf
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((stf) obj).a(oyVar);
        }
    }
}
