// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class jh5 implements kq3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jh5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // kq3
    public final void dispose() {
        switch (this.a) {
            case 0:
                kh5 kh5Var = (kh5) this.b;
                kh5Var.c.removeCallbacks((sxb) this.c);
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
