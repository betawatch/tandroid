// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class gu extends s85 {
    public final /* synthetic */ lu S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu(lu luVar) {
        super(true);
        this.S = luVar;
    }

    @Override // r85, a86, kc9
    public final boolean x0() {
        return false;
    }

    @Override // s85
    public final boolean z1(int i) {
        byte b;
        lu luVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = luVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        ku kuVar = luVar.w;
        r77 r77Var = (r77) kuVar.b.get(pageBlock);
        if (r77Var.a != r77Var.b && (b = r77Var.c) == r77Var.d && b != 0) {
            int size = kuVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                r77 r77Var2 = (r77) kuVar.a.get(i2);
                if (r77Var2 != r77Var) {
                    byte b2 = r77Var2.c;
                    byte b3 = r77Var.c;
                    if (b2 <= b3 && r77Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
