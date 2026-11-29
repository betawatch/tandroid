// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nbf implements xbf {
    public final ArrayList a;

    public nbf(Context context, hbf hbfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        hbfVar.getClass();
        arrayList.add(new qcf(context, hbfVar));
    }

    @Override // xbf
    public final void a(ry ryVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xbf) obj).a(ryVar);
        }
    }
}
