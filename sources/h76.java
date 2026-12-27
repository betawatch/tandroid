// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class h76 extends z6e {
    public final /* synthetic */ g15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h76(Iterator it, g15 g15Var) {
        super(it);
        this.b = g15Var;
    }

    @Override // z6e
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
