// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gv extends ug5 {
    public final /* synthetic */ lv S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv(lv lvVar) {
        super(true);
        this.S = lvVar;
    }

    @Override // tg5, ug6, nn9
    public final boolean x0() {
        return false;
    }

    @Override // ug5
    public final boolean z1(int i) {
        byte b;
        lv lvVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = lvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        kv kvVar = lvVar.w;
        mg7 mg7Var = (mg7) kvVar.b.get(pageBlock);
        if (mg7Var.a != mg7Var.b && (b = mg7Var.c) == mg7Var.d && b != 0) {
            int size = kvVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                mg7 mg7Var2 = (mg7) kvVar.a.get(i2);
                if (mg7Var2 != mg7Var) {
                    byte b2 = mg7Var2.c;
                    byte b3 = mg7Var.c;
                    if (b2 <= b3 && mg7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
