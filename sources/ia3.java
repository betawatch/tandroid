// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ia3 extends xy2 {
    public Object a;
    public Object b;
    public Serializable c;
    public zd9 d;
    public boolean e;
    public int f;
    public /* synthetic */ Object h;
    public final /* synthetic */ na3 n;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia3(na3 na3Var, xy2 xy2Var) {
        super(xy2Var);
        this.n = na3Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= TLObject.FLAG_31;
        return this.n.h(false, this);
    }
}
