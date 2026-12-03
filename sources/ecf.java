// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ecf implements wbf {
    public final ArrayList a;

    public ecf(Context context, sbf sbfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        sbfVar.getClass();
        arrayList.add(new bdf(context, sbfVar));
    }

    @Override // wbf
    public final void a(qib qibVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wbf) obj).a(qibVar);
        }
    }
}
