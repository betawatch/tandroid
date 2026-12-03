// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class km {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((jm) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        jm jmVar = (jm) this.a.remove(i);
        HashMap hashMap = this.b;
        mm mmVar = (mm) hashMap.get(jmVar.c);
        if (mmVar == null) {
            dl4.i("!!!");
            return;
        }
        ArrayList arrayList = mmVar.b;
        arrayList.remove(jmVar);
        mmVar.a();
        if (arrayList.isEmpty()) {
            hashMap.remove(jmVar.c);
            this.c.remove(mmVar);
        }
        dm dmVar = jmVar.f;
        if (dmVar != null) {
            dmVar.n(jmVar);
        }
    }
}
