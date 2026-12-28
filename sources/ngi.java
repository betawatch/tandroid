// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ngi implements mgi {
    public final ArrayList a;

    public ngi(Context context, ggi ggiVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ggiVar.getClass();
        arrayList.add(new xgi(context, ggiVar));
    }

    @Override // mgi
    public final void a(cz czVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mgi) obj).a(czVar);
        }
    }
}
