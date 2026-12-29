// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qv extends qd5 {
    public final /* synthetic */ vv S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv(vv vvVar) {
        super(true);
        this.S = vvVar;
    }

    @Override // pd5, xb6, nh9
    public final boolean x0() {
        return false;
    }

    @Override // qd5
    public final boolean z1(int i) {
        byte b;
        vv vvVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = vvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        uv uvVar = vvVar.w;
        ub7 ub7Var = (ub7) uvVar.b.get(pageBlock);
        if (ub7Var.a != ub7Var.b && (b = ub7Var.c) == ub7Var.d && b != 0) {
            int size = uvVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                ub7 ub7Var2 = (ub7) uvVar.a.get(i2);
                if (ub7Var2 != ub7Var) {
                    byte b2 = ub7Var2.c;
                    byte b3 = ub7Var.c;
                    if (b2 <= b3 && ub7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
