// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class mq5 implements uv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mq5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // uv3
    public final void dispose() {
        switch (this.a) {
            case 0:
                nq5 nq5Var = (nq5) this.b;
                nq5Var.c.removeCallbacks((rwd) this.c);
                return;
            default:
                String str = (String) this.b;
                tw7 tw7Var = (tw7) this.c;
                synchronized (uw7.b) {
                    LinkedHashMap linkedHashMap = uw7.c;
                    uw7 uw7Var = (uw7) linkedHashMap.get(str);
                    if (uw7Var != null) {
                        uw7Var.a.remove(tw7Var);
                        if (uw7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            uw7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
