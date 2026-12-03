// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class g8f implements x8f {
    public final ArrayList a;

    public g8f(Context context, o7f o7fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        o7fVar.getClass();
        arrayList.add(new baf(context, o7fVar));
    }

    @Override // x8f
    public final void a(ey eyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((x8f) obj).a(eyVar);
        }
    }
}
