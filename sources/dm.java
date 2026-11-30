// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dm {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((cm) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        cm cmVar = (cm) this.a.remove(i);
        HashMap hashMap = this.b;
        fm fmVar = (fm) hashMap.get(cmVar.c);
        if (fmVar == null) {
            oj4.i("!!!");
            return;
        }
        ArrayList arrayList = fmVar.b;
        arrayList.remove(cmVar);
        fmVar.a();
        if (arrayList.isEmpty()) {
            hashMap.remove(cmVar.c);
            this.c.remove(fmVar);
        }
        wl wlVar = cmVar.f;
        if (wlVar != null) {
            wlVar.n(cmVar);
        }
    }
}
