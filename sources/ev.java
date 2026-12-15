// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ev extends cc5 {
    public final /* synthetic */ jv S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev(jv jvVar) {
        super(true);
        this.S = jvVar;
    }

    @Override // bc5, ob6, qg9
    public final boolean x0() {
        return false;
    }

    @Override // cc5
    public final boolean z1(int i) {
        byte b;
        jv jvVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = jvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        iv ivVar = jvVar.w;
        ta7 ta7Var = (ta7) ivVar.b.get(pageBlock);
        if (ta7Var.a != ta7Var.b && (b = ta7Var.c) == ta7Var.d && b != 0) {
            int size = ivVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                ta7 ta7Var2 = (ta7) ivVar.a.get(i2);
                if (ta7Var2 != ta7Var) {
                    byte b2 = ta7Var2.c;
                    byte b3 = ta7Var.c;
                    if (b2 <= b3 && ta7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
