// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class if5 implements op3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ if5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // op3
    public final void dispose() {
        switch (this.a) {
            case 0:
                jf5 jf5Var = (jf5) this.b;
                jf5Var.c.removeCallbacks((dvb) this.c);
                return;
            default:
                String str = (String) this.b;
                mk7 mk7Var = (mk7) this.c;
                synchronized (nk7.b) {
                    LinkedHashMap linkedHashMap = nk7.c;
                    nk7 nk7Var = (nk7) linkedHashMap.get(str);
                    if (nk7Var != null) {
                        nk7Var.a.remove(mk7Var);
                        if (nk7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            nk7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
