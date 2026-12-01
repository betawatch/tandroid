// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class q1f {
    public static final void a(int i, int i2, lda ldaVar) {
        ldaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(ldaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new uj7(ldaVar.a(), arrayList);
    }
}
