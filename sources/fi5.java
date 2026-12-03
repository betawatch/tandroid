// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class fi5 implements gr3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fi5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // gr3
    public final void dispose() {
        switch (this.a) {
            case 0:
                gi5 gi5Var = (gi5) this.b;
                gi5Var.c.removeCallbacks((kyb) this.c);
                return;
            default:
                String str = (String) this.b;
                en7 en7Var = (en7) this.c;
                synchronized (fn7.b) {
                    LinkedHashMap linkedHashMap = fn7.c;
                    fn7 fn7Var = (fn7) linkedHashMap.get(str);
                    if (fn7Var != null) {
                        fn7Var.a.remove(en7Var);
                        if (fn7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            fn7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
