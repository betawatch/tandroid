// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class eb3 extends rz2 {
    public Object a;
    public Object b;
    public Serializable c;
    public lh9 d;
    public boolean e;
    public int f;
    public /* synthetic */ Object h;
    public final /* synthetic */ jb3 n;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb3(jb3 jb3Var, rz2 rz2Var) {
        super(rz2Var);
        this.n = jb3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= TLObject.FLAG_31;
        return this.n.h(false, this);
    }
}
