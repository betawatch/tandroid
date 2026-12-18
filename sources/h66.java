// default package

import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h66 extends rlc {
    public final /* synthetic */ h05 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h66(Iterator it, h05 h05Var) {
        super(it);
        this.b = h05Var;
    }

    @Override // rlc
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
