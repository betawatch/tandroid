// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cg5 implements vp3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cg5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // vp3
    public final void dispose() {
        switch (this.a) {
            case 0:
                dg5 dg5Var = (dg5) this.b;
                dg5Var.c.removeCallbacks((vze) this.c);
                return;
            default:
                String str = (String) this.b;
                zj7 zj7Var = (zj7) this.c;
                synchronized (ak7.b) {
                    LinkedHashMap linkedHashMap = ak7.c;
                    ak7 ak7Var = (ak7) linkedHashMap.get(str);
                    if (ak7Var != null) {
                        ak7Var.a.remove(zj7Var);
                        if (ak7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            ak7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
