// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class hl5 implements hs3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hl5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // hs3
    public final void dispose() {
        switch (this.a) {
            case 0:
                il5 il5Var = (il5) this.b;
                il5Var.c.removeCallbacks((p5c) this.c);
                return;
            default:
                String str = (String) this.b;
                tq7 tq7Var = (tq7) this.c;
                synchronized (uq7.b) {
                    LinkedHashMap linkedHashMap = uq7.c;
                    uq7 uq7Var = (uq7) linkedHashMap.get(str);
                    if (uq7Var != null) {
                        uq7Var.a.remove(tq7Var);
                        if (uq7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            uq7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
