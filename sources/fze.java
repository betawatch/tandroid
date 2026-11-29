// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class fze {
    public static final void a(int i, int i2, hba hbaVar) {
        hbaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(hbaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new mi7(hbaVar.a(), arrayList);
    }
}
