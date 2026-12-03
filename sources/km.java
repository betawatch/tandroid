// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
            el4.i("!!!");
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
