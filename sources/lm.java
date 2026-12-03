// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lm {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((km) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        km kmVar = (km) this.a.remove(i);
        HashMap hashMap = this.b;
        nm nmVar = (nm) hashMap.get(kmVar.c);
        if (nmVar == null) {
            el4.i("!!!");
            return;
        }
        ArrayList arrayList = nmVar.b;
        arrayList.remove(kmVar);
        nmVar.a();
        if (arrayList.isEmpty()) {
            hashMap.remove(kmVar.c);
            this.c.remove(nmVar);
        }
        em emVar = kmVar.f;
        if (emVar != null) {
            emVar.n(kmVar);
        }
    }
}
