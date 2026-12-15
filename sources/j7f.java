// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class j7f {
    public static final void a(int i, int i2, rha rhaVar) {
        rhaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(rhaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new bn7(rhaVar.a(), arrayList);
    }
}
