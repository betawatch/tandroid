// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class q5i implements a6i {
    public final ArrayList a;

    public q5i(Context context, j5i j5iVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        j5iVar.getClass();
        arrayList.add(new s6i(context, j5iVar));
    }

    @Override // a6i
    public final void a(cz czVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((a6i) obj).a(czVar);
        }
    }
}
