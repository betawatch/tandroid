// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class r1f {
    public static final void a(int i, int i2, mda mdaVar) {
        mdaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(mdaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new uj7(mdaVar.a(), arrayList);
    }
}
