// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class rq5 implements yv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rq5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // yv3
    public final void dispose() {
        switch (this.a) {
            case 0:
                sq5 sq5Var = (sq5) this.b;
                sq5Var.c.removeCallbacks((dcc) this.c);
                return;
            default:
                String str = (String) this.b;
                jw7 jw7Var = (jw7) this.c;
                synchronized (kw7.b) {
                    LinkedHashMap linkedHashMap = kw7.c;
                    kw7 kw7Var = (kw7) linkedHashMap.get(str);
                    if (kw7Var != null) {
                        kw7Var.a.remove(jw7Var);
                        if (kw7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            kw7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
