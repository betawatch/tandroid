// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
