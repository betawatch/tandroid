// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class ei5 implements fr3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ei5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // fr3
    public final void dispose() {
        switch (this.a) {
            case 0:
                fi5 fi5Var = (fi5) this.b;
                fi5Var.c.removeCallbacks((lyb) this.c);
                return;
            default:
                String str = (String) this.b;
                en7 en7Var = (en7) this.c;
                synchronized (fn7.b) {
                    LinkedHashMap linkedHashMap = fn7.c;
                    fn7 fn7Var = (fn7) linkedHashMap.get(str);
                    if (fn7Var != null) {
                        fn7Var.a.remove(en7Var);
                        if (fn7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            fn7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
