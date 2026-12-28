// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bzh implements rzh {
    public final ArrayList a;

    public bzh(Context context, iyh iyhVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        iyhVar.getClass();
        arrayList.add(new v0i(context, iyhVar));
    }

    @Override // rzh
    public final void a(cz czVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rzh) obj).a(czVar);
        }
    }
}
