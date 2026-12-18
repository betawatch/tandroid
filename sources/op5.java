// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class op5 implements tu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ op5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // tu3
    public final void dispose() {
        switch (this.a) {
            case 0:
                pp5 pp5Var = (pp5) this.b;
                pp5Var.c.removeCallbacks((ibc) this.c);
                return;
            default:
                String str = (String) this.b;
                mv7 mv7Var = (mv7) this.c;
                synchronized (nv7.b) {
                    LinkedHashMap linkedHashMap = nv7.c;
                    nv7 nv7Var = (nv7) linkedHashMap.get(str);
                    if (nv7Var != null) {
                        nv7Var.a.remove(mv7Var);
                        if (nv7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            nv7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
