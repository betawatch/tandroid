// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class kh5 implements lq3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kh5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // lq3
    public final void dispose() {
        switch (this.a) {
            case 0:
                lh5 lh5Var = (lh5) this.b;
                lh5Var.c.removeCallbacks((qxb) this.c);
                return;
            default:
                String str = (String) this.b;
                om7 om7Var = (om7) this.c;
                synchronized (pm7.b) {
                    LinkedHashMap linkedHashMap = pm7.c;
                    pm7 pm7Var = (pm7) linkedHashMap.get(str);
                    if (pm7Var != null) {
                        pm7Var.a.remove(om7Var);
                        if (pm7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            pm7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
