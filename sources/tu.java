// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tu extends n95 {
    public final /* synthetic */ yu S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu(yu yuVar) {
        super(true);
        this.S = yuVar;
    }

    @Override // m95, v86, ad9
    public final boolean x0() {
        return false;
    }

    @Override // n95
    public final boolean z1(int i) {
        byte b;
        yu yuVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = yuVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        xu xuVar = yuVar.w;
        l87 l87Var = (l87) xuVar.b.get(pageBlock);
        if (l87Var.a != l87Var.b && (b = l87Var.c) == l87Var.d && b != 0) {
            int size = xuVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                l87 l87Var2 = (l87) xuVar.a.get(i2);
                if (l87Var2 != l87Var) {
                    byte b2 = l87Var2.c;
                    byte b3 = l87Var.c;
                    if (b2 <= b3 && l87Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
