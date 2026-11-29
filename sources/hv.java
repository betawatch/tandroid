// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hv extends n75 {
    public final /* synthetic */ mv S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv(mv mvVar) {
        super(true);
        this.S = mvVar;
    }

    @Override // m75, v66, ia9
    public final boolean x0() {
        return false;
    }

    @Override // n75
    public final boolean z1(int i) {
        byte b;
        mv mvVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = mvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        lv lvVar = mvVar.w;
        k67 k67Var = (k67) lvVar.b.get(pageBlock);
        if (k67Var.a != k67Var.b && (b = k67Var.c) == k67Var.d && b != 0) {
            int size = lvVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                k67 k67Var2 = (k67) lvVar.a.get(i2);
                if (k67Var2 != k67Var) {
                    byte b2 = k67Var2.c;
                    byte b3 = k67Var.c;
                    if (b2 <= b3 && k67Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
