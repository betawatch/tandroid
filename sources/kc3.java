// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kc3 extends w03 {
    public Object a;
    public Object b;
    public Serializable c;
    public mo9 d;
    public boolean e;
    public int f;
    public /* synthetic */ Object h;
    public final /* synthetic */ pc3 n;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc3(pc3 pc3Var, w03 w03Var) {
        super(w03Var);
        this.n = pc3Var;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= TLObject.FLAG_31;
        return this.n.h(false, this);
    }
}
