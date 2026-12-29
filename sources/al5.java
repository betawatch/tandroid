// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class al5 implements us3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ al5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // us3
    public final void dispose() {
        switch (this.a) {
            case 0:
                bl5 bl5Var = (bl5) this.b;
                bl5Var.c.removeCallbacks((uqe) this.c);
                return;
            default:
                String str = (String) this.b;
                uq7 uq7Var = (uq7) this.c;
                synchronized (vq7.b) {
                    LinkedHashMap linkedHashMap = vq7.c;
                    vq7 vq7Var = (vq7) linkedHashMap.get(str);
                    if (vq7Var != null) {
                        vq7Var.a.remove(uq7Var);
                        if (vq7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            vq7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
