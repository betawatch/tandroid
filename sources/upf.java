// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class upf implements tpf {
    public final ArrayList a;

    public upf(Context context, npf npfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        npfVar.getClass();
        arrayList.add(new eqf(context, npfVar));
    }

    @Override // tpf
    public final void a(ey eyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((tpf) obj).a(eyVar);
        }
    }
}
