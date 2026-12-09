// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ev extends hb5 {
    public final /* synthetic */ jv S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev(jv jvVar) {
        super(true);
        this.S = jvVar;
    }

    @Override // gb5, ra6, tf9
    public final boolean x0() {
        return false;
    }

    @Override // hb5
    public final boolean z1(int i) {
        byte b;
        jv jvVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = jvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        iv ivVar = jvVar.w;
        ha7 ha7Var = (ha7) ivVar.b.get(pageBlock);
        if (ha7Var.a != ha7Var.b && (b = ha7Var.c) == ha7Var.d && b != 0) {
            int size = ivVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                ha7 ha7Var2 = (ha7) ivVar.a.get(i2);
                if (ha7Var2 != ha7Var) {
                    byte b2 = ha7Var2.c;
                    byte b3 = ha7Var.c;
                    if (b2 <= b3 && ha7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
