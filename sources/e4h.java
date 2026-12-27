// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class e4h {
    public static final void a(int i, int i2, xqa xqaVar) {
        xqaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(xqaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new au7(xqaVar.a(), arrayList);
    }
}
