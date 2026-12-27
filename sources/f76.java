// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f76 extends n5e {
    public final /* synthetic */ f15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f76(Iterator it, f15 f15Var) {
        super(it);
        this.b = f15Var;
    }

    @Override // n5e
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
