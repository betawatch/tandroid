// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class huf implements guf {
    public final ArrayList a;

    public huf(Context context, auf aufVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        aufVar.getClass();
        arrayList.add(new ruf(context, aufVar));
    }

    @Override // guf
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((guf) obj).a(oyVar);
        }
    }
}
