// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class n0f {
    public static final void a(int i, int i2, hca hcaVar) {
        hcaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(hcaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new ti7(hcaVar.a(), arrayList);
    }
}
