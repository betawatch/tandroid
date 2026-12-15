// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cgf implements vff {
    public final ArrayList a;

    public cgf(Context context, qff qffVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        qffVar.getClass();
        arrayList.add(new zgf(context, qffVar));
    }

    @Override // vff
    public final void a(bza bzaVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vff) obj).a(bzaVar);
        }
    }
}
