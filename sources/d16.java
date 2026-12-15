// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d16 extends hdc {
    public final /* synthetic */ fw4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d16(Iterator it, fw4 fw4Var) {
        super(it);
        this.b = fw4Var;
    }

    @Override // hdc
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
