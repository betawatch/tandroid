// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uu extends w95 {
    public final /* synthetic */ zu S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu(zu zuVar) {
        super(true);
        this.S = zuVar;
    }

    @Override // v95, g96, fe9
    public final boolean x0() {
        return false;
    }

    @Override // w95
    public final boolean z1(int i) {
        byte b;
        zu zuVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = zuVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        yu yuVar = zuVar.w;
        w87 w87Var = (w87) yuVar.b.get(pageBlock);
        if (w87Var.a != w87Var.b && (b = w87Var.c) == w87Var.d && b != 0) {
            int size = yuVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                w87 w87Var2 = (w87) yuVar.a.get(i2);
                if (w87Var2 != w87Var) {
                    byte b2 = w87Var2.c;
                    byte b3 = w87Var.c;
                    if (b2 <= b3 && w87Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
