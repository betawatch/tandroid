// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class k5f {
    public static final void a(int i, int i2, oga ogaVar) {
        ogaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(ogaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new lm7(ogaVar.a(), arrayList);
    }
}
