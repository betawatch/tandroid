// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ev extends ec5 {
    public final /* synthetic */ jv S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev(jv jvVar) {
        super(true);
        this.S = jvVar;
    }

    @Override // dc5, qb6, sg9
    public final boolean x0() {
        return false;
    }

    @Override // ec5
    public final boolean z1(int i) {
        byte b;
        jv jvVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = jvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        iv ivVar = jvVar.w;
        va7 va7Var = (va7) ivVar.b.get(pageBlock);
        if (va7Var.a != va7Var.b && (b = va7Var.c) == va7Var.d && b != 0) {
            int size = ivVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                va7 va7Var2 = (va7) ivVar.a.get(i2);
                if (va7Var2 != va7Var) {
                    byte b2 = va7Var2.c;
                    byte b3 = va7Var.c;
                    if (b2 <= b3 && va7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
