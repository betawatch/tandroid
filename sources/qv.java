// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qv extends od5 {
    public final /* synthetic */ vv S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv(vv vvVar) {
        super(true);
        this.S = vvVar;
    }

    @Override // nd5, tb6, vf9
    public final boolean x0() {
        return false;
    }

    @Override // od5
    public final boolean z1(int i) {
        byte b;
        vv vvVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = vvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        uv uvVar = vvVar.w;
        oa7 oa7Var = (oa7) uvVar.b.get(pageBlock);
        if (oa7Var.a != oa7Var.b && (b = oa7Var.c) == oa7Var.d && b != 0) {
            int size = uvVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                oa7 oa7Var2 = (oa7) uvVar.a.get(i2);
                if (oa7Var2 != oa7Var) {
                    byte b2 = oa7Var2.c;
                    byte b3 = oa7Var.c;
                    if (b2 <= b3 && oa7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
