// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class tk5 implements ds3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tk5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ds3
    public final void dispose() {
        switch (this.a) {
            case 0:
                uk5 uk5Var = (uk5) this.b;
                uk5Var.c.removeCallbacks((v2c) this.c);
                return;
            default:
                String str = (String) this.b;
                op7 op7Var = (op7) this.c;
                synchronized (pp7.b) {
                    LinkedHashMap linkedHashMap = pp7.c;
                    pp7 pp7Var = (pp7) linkedHashMap.get(str);
                    if (pp7Var != null) {
                        pp7Var.a.remove(op7Var);
                        if (pp7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            pp7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
