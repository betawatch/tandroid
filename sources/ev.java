// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ev extends bc5 {
    public final /* synthetic */ jv S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev(jv jvVar) {
        super(true);
        this.S = jvVar;
    }

    @Override // ac5, nb6, pg9
    public final boolean x0() {
        return false;
    }

    @Override // bc5
    public final boolean z1(int i) {
        byte b;
        jv jvVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = jvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        iv ivVar = jvVar.w;
        sa7 sa7Var = (sa7) ivVar.b.get(pageBlock);
        if (sa7Var.a != sa7Var.b && (b = sa7Var.c) == sa7Var.d && b != 0) {
            int size = ivVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                sa7 sa7Var2 = (sa7) ivVar.a.get(i2);
                if (sa7Var2 != sa7Var) {
                    byte b2 = sa7Var2.c;
                    byte b3 = sa7Var.c;
                    if (b2 <= b3 && sa7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
