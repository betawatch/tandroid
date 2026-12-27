// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ew extends qh5 {
    public final /* synthetic */ jw S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew(jw jwVar) {
        super(true);
        this.S = jwVar;
    }

    @Override // ph5, vh6, bo9
    public final boolean x0() {
        return false;
    }

    @Override // qh5
    public final boolean z1(int i) {
        byte b;
        jw jwVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = jwVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        iw iwVar = jwVar.w;
        zg7 zg7Var = (zg7) iwVar.b.get(pageBlock);
        if (zg7Var.a != zg7Var.b && (b = zg7Var.c) == zg7Var.d && b != 0) {
            int size = iwVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                zg7 zg7Var2 = (zg7) iwVar.a.get(i2);
                if (zg7Var2 != zg7Var) {
                    byte b2 = zg7Var2.c;
                    byte b3 = zg7Var.c;
                    if (b2 <= b3 && zg7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
