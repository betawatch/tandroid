// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class uk5 implements es3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uk5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // es3
    public final void dispose() {
        switch (this.a) {
            case 0:
                vk5 vk5Var = (vk5) this.b;
                vk5Var.c.removeCallbacks((x2c) this.c);
                return;
            default:
                String str = (String) this.b;
                pp7 pp7Var = (pp7) this.c;
                synchronized (qp7.b) {
                    LinkedHashMap linkedHashMap = qp7.c;
                    qp7 qp7Var = (qp7) linkedHashMap.get(str);
                    if (qp7Var != null) {
                        qp7Var.a.remove(pp7Var);
                        if (qp7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            qp7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
