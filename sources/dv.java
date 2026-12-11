// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dv extends hb5 {
    public final /* synthetic */ iv S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv(iv ivVar) {
        super(true);
        this.S = ivVar;
    }

    @Override // gb5, pa6, kf9
    public final boolean x0() {
        return false;
    }

    @Override // hb5
    public final boolean z1(int i) {
        byte b;
        iv ivVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = ivVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        hv hvVar = ivVar.w;
        u97 u97Var = (u97) hvVar.b.get(pageBlock);
        if (u97Var.a != u97Var.b && (b = u97Var.c) == u97Var.d && b != 0) {
            int size = hvVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                u97 u97Var2 = (u97) hvVar.a.get(i2);
                if (u97Var2 != u97Var) {
                    byte b2 = u97Var2.c;
                    byte b3 = u97Var.c;
                    if (b2 <= b3 && u97Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
