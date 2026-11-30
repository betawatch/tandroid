// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mg5 implements rp3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mg5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // rp3
    public final void dispose() {
        switch (this.a) {
            case 0:
                ng5 ng5Var = (ng5) this.b;
                ng5Var.c.removeCallbacks((kwb) this.c);
                return;
            default:
                String str = (String) this.b;
                ol7 ol7Var = (ol7) this.c;
                synchronized (pl7.b) {
                    LinkedHashMap linkedHashMap = pl7.c;
                    pl7 pl7Var = (pl7) linkedHashMap.get(str);
                    if (pl7Var != null) {
                        pl7Var.a.remove(ol7Var);
                        if (pl7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            pl7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
