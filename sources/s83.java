// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class s83 extends jx2 {
    public Object a;
    public Object b;
    public Serializable c;
    public xa9 d;
    public boolean e;
    public int f;
    public /* synthetic */ Object h;
    public final /* synthetic */ x83 n;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s83(x83 x83Var, jx2 jx2Var) {
        super(jx2Var);
        this.n = x83Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= TLObject.FLAG_31;
        return this.n.h(false, this);
    }
}
