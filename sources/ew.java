// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ew extends sh5 {
    public final /* synthetic */ jw S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew(jw jwVar) {
        super(true);
        this.S = jwVar;
    }

    @Override // rh5, xh6, ap9
    public final boolean x0() {
        return false;
    }

    @Override // sh5
    public final boolean z1(int i) {
        byte b;
        jw jwVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = jwVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        iw iwVar = jwVar.w;
        nh7 nh7Var = (nh7) iwVar.b.get(pageBlock);
        if (nh7Var.a != nh7Var.b && (b = nh7Var.c) == nh7Var.d && b != 0) {
            int size = iwVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                nh7 nh7Var2 = (nh7) iwVar.a.get(i2);
                if (nh7Var2 != nh7Var) {
                    byte b2 = nh7Var2.c;
                    byte b3 = nh7Var.c;
                    if (b2 <= b3 && nh7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
