// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ti5 implements lr3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ti5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // lr3
    public final void dispose() {
        switch (this.a) {
            case 0:
                ui5 ui5Var = (ui5) this.b;
                ui5Var.c.removeCallbacks((h0c) this.c);
                return;
            default:
                String str = (String) this.b;
                vn7 vn7Var = (vn7) this.c;
                synchronized (wn7.b) {
                    LinkedHashMap linkedHashMap = wn7.c;
                    wn7 wn7Var = (wn7) linkedHashMap.get(str);
                    if (wn7Var != null) {
                        wn7Var.a.remove(vn7Var);
                        if (wn7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            wn7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
