// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
