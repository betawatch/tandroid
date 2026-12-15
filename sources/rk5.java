// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class rk5 implements bs3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rk5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // bs3
    public final void dispose() {
        switch (this.a) {
            case 0:
                sk5 sk5Var = (sk5) this.b;
                sk5Var.c.removeCallbacks((n2c) this.c);
                return;
            default:
                String str = (String) this.b;
                lp7 lp7Var = (lp7) this.c;
                synchronized (mp7.b) {
                    LinkedHashMap linkedHashMap = mp7.c;
                    mp7 mp7Var = (mp7) linkedHashMap.get(str);
                    if (mp7Var != null) {
                        mp7Var.a.remove(lp7Var);
                        if (mp7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            mp7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
