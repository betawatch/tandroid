// default package

import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class a16 extends ddc {
    public final /* synthetic */ cw4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a16(Iterator it, cw4 cw4Var) {
        super(it);
        this.b = cw4Var;
    }

    @Override // ddc
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
