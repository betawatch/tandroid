// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class di5 implements fr3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ di5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // fr3
    public final void dispose() {
        switch (this.a) {
            case 0:
                ei5 ei5Var = (ei5) this.b;
                ei5Var.c.removeCallbacks((kyb) this.c);
                return;
            default:
                String str = (String) this.b;
                dn7 dn7Var = (dn7) this.c;
                synchronized (en7.b) {
                    LinkedHashMap linkedHashMap = en7.c;
                    en7 en7Var = (en7) linkedHashMap.get(str);
                    if (en7Var != null) {
                        en7Var.a.remove(dn7Var);
                        if (en7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            en7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
