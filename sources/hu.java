// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hu extends v75 {
    public final /* synthetic */ mu S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu(mu muVar) {
        super(true);
        this.S = muVar;
    }

    @Override // u75, e76, fb9
    public final boolean x0() {
        return false;
    }

    @Override // v75
    public final boolean z1(int i) {
        byte b;
        mu muVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = muVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        lu luVar = muVar.w;
        s67 s67Var = (s67) luVar.b.get(pageBlock);
        if (s67Var.a != s67Var.b && (b = s67Var.c) == s67Var.d && b != 0) {
            int size = luVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                s67 s67Var2 = (s67) luVar.a.get(i2);
                if (s67Var2 != s67Var) {
                    byte b2 = s67Var2.c;
                    byte b3 = s67Var.c;
                    if (b2 <= b3 && s67Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
