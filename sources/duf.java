// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class duf implements cuf {
    public final ArrayList a;

    public duf(Context context, wtf wtfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        wtfVar.getClass();
        arrayList.add(new nuf(context, wtfVar));
    }

    @Override // cuf
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cuf) obj).a(oyVar);
        }
    }
}
