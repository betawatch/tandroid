// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gw extends bi5 {
    public final /* synthetic */ lw S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw(lw lwVar) {
        super(true);
        this.S = lwVar;
    }

    @Override // ai5, di6, gp9
    public final boolean x0() {
        return false;
    }

    @Override // bi5
    public final boolean z1(int i) {
        byte b;
        lw lwVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = lwVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        kw kwVar = lwVar.w;
        xh7 xh7Var = (xh7) kwVar.b.get(pageBlock);
        if (xh7Var.a != xh7Var.b && (b = xh7Var.c) == xh7Var.d && b != 0) {
            int size = kwVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                xh7 xh7Var2 = (xh7) kwVar.a.get(i2);
                if (xh7Var2 != xh7Var) {
                    byte b2 = xh7Var2.c;
                    byte b3 = xh7Var.c;
                    if (b2 <= b3 && xh7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
