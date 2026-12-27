// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class kq5 implements tv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kq5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // tv3
    public final void dispose() {
        switch (this.a) {
            case 0:
                lq5 lq5Var = (lq5) this.b;
                lq5Var.c.removeCallbacks((evd) this.c);
                return;
            default:
                String str = (String) this.b;
                fw7 fw7Var = (fw7) this.c;
                synchronized (gw7.b) {
                    LinkedHashMap linkedHashMap = gw7.c;
                    gw7 gw7Var = (gw7) linkedHashMap.get(str);
                    if (gw7Var != null) {
                        gw7Var.a.remove(fw7Var);
                        if (gw7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            gw7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
