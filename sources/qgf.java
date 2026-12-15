// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qgf implements jgf {
    public final ArrayList a;

    public qgf(Context context, egf egfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        egfVar.getClass();
        arrayList.add(new nhf(context, egfVar));
    }

    @Override // jgf
    public final void a(ugc ugcVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jgf) obj).a(ugcVar);
        }
    }
}
