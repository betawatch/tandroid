// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gu extends t85 {
    public final /* synthetic */ lu S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu(lu luVar) {
        super(true);
        this.S = luVar;
    }

    @Override // s85, b86, jc9
    public final boolean x0() {
        return false;
    }

    @Override // t85
    public final boolean z1(int i) {
        byte b;
        lu luVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = luVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        ku kuVar = luVar.w;
        s77 s77Var = (s77) kuVar.b.get(pageBlock);
        if (s77Var.a != s77Var.b && (b = s77Var.c) == s77Var.d && b != 0) {
            int size = kuVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                s77 s77Var2 = (s77) kuVar.a.get(i2);
                if (s77Var2 != s77Var) {
                    byte b2 = s77Var2.c;
                    byte b3 = s77Var.c;
                    if (b2 <= b3 && s77Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
