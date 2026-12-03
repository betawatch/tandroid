// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tu extends m95 {
    public final /* synthetic */ yu S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu(yu yuVar) {
        super(true);
        this.S = yuVar;
    }

    @Override // l95, u86, zc9
    public final boolean x0() {
        return false;
    }

    @Override // m95
    public final boolean z1(int i) {
        byte b;
        yu yuVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = yuVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        xu xuVar = yuVar.w;
        k87 k87Var = (k87) xuVar.b.get(pageBlock);
        if (k87Var.a != k87Var.b && (b = k87Var.c) == k87Var.d && b != 0) {
            int size = xuVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                k87 k87Var2 = (k87) xuVar.a.get(i2);
                if (k87Var2 != k87Var) {
                    byte b2 = k87Var2.c;
                    byte b3 = k87Var.c;
                    if (b2 <= b3 && k87Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
