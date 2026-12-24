// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ev extends kc5 {
    public final /* synthetic */ jv S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev(jv jvVar) {
        super(true);
        this.S = jvVar;
    }

    @Override // jc5, cc6, ni9
    public final boolean x0() {
        return false;
    }

    @Override // kc5
    public final boolean z1(int i) {
        byte b;
        jv jvVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = jvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        iv ivVar = jvVar.w;
        xb7 xb7Var = (xb7) ivVar.b.get(pageBlock);
        if (xb7Var.a != xb7Var.b && (b = xb7Var.c) == xb7Var.d && b != 0) {
            int size = ivVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                xb7 xb7Var2 = (xb7) ivVar.a.get(i2);
                if (xb7Var2 != xb7Var) {
                    byte b2 = xb7Var2.c;
                    byte b3 = xb7Var.c;
                    if (b2 <= b3 && xb7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
