// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
