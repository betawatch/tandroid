// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qm {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((pm) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        pm pmVar = (pm) this.a.remove(i);
        HashMap hashMap = this.b;
        sm smVar = (sm) hashMap.get(pmVar.c);
        if (smVar == null) {
            ql4.i("!!!");
            return;
        }
        ArrayList arrayList = smVar.b;
        arrayList.remove(pmVar);
        smVar.a();
        if (arrayList.isEmpty()) {
            hashMap.remove(pmVar.c);
            this.c.remove(smVar);
        }
        jm jmVar = pmVar.f;
        if (jmVar != null) {
            jmVar.n(pmVar);
        }
    }
}
