// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ni5 implements gr3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ni5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // gr3
    public final void dispose() {
        switch (this.a) {
            case 0:
                oi5 oi5Var = (oi5) this.b;
                oi5Var.c.removeCallbacks((a0c) this.c);
                return;
            default:
                String str = (String) this.b;
                pn7 pn7Var = (pn7) this.c;
                synchronized (qn7.b) {
                    LinkedHashMap linkedHashMap = qn7.c;
                    qn7 qn7Var = (qn7) linkedHashMap.get(str);
                    if (qn7Var != null) {
                        qn7Var.a.remove(pn7Var);
                        if (qn7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            qn7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
