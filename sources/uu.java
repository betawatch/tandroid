// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class uu extends o95 {
    public final /* synthetic */ zu S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu(zu zuVar) {
        super(true);
        this.S = zuVar;
    }

    @Override // n95, w86, ad9
    public final boolean x0() {
        return false;
    }

    @Override // o95
    public final boolean z1(int i) {
        byte b;
        zu zuVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = zuVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        yu yuVar = zuVar.w;
        m87 m87Var = (m87) yuVar.b.get(pageBlock);
        if (m87Var.a != m87Var.b && (b = m87Var.c) == m87Var.d && b != 0) {
            int size = yuVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                m87 m87Var2 = (m87) yuVar.a.get(i2);
                if (m87Var2 != m87Var) {
                    byte b2 = m87Var2.c;
                    byte b3 = m87Var.c;
                    if (b2 <= b3 && m87Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
