// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ln {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((kn) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        kn knVar = (kn) this.a.remove(i);
        HashMap hashMap = this.b;
        nn nnVar = (nn) hashMap.get(knVar.c);
        if (nnVar == null) {
            zi4.h("!!!");
            return;
        }
        ArrayList arrayList = nnVar.b;
        arrayList.remove(knVar);
        if (arrayList.isEmpty()) {
            hashMap.remove(knVar.c);
            this.c.remove(nnVar);
        }
        en enVar = knVar.f;
        if (enVar != null) {
            enVar.n(knVar);
        }
    }
}
