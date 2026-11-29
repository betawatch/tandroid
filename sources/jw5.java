// default package

import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jw5 extends y5c {
    public final /* synthetic */ gt4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw5(Iterator it, gt4 gt4Var) {
        super(it);
        this.b = gt4Var;
    }

    @Override // y5c
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
