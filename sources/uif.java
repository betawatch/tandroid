// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uif implements ejf {
    public final ArrayList a;

    public uif(Context context, nif nifVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        nifVar.getClass();
        arrayList.add(new wjf(context, nifVar));
    }

    @Override // ejf
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ejf) obj).a(oyVar);
        }
    }
}
