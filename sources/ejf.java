// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ejf implements ojf {
    public final ArrayList a;

    public ejf(Context context, xif xifVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        xifVar.getClass();
        arrayList.add(new gkf(context, xifVar));
    }

    @Override // ojf
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ojf) obj).a(oyVar);
        }
    }
}
