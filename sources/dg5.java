// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class dg5 implements lq3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dg5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // lq3
    public final void dispose() {
        switch (this.a) {
            case 0:
                eg5 eg5Var = (eg5) this.b;
                eg5Var.c.removeCallbacks((pvb) this.c);
                return;
            default:
                String str = (String) this.b;
                hl7 hl7Var = (hl7) this.c;
                synchronized (il7.b) {
                    LinkedHashMap linkedHashMap = il7.c;
                    il7 il7Var = (il7) linkedHashMap.get(str);
                    if (il7Var != null) {
                        il7Var.a.remove(hl7Var);
                        if (il7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            il7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
