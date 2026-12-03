// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class o2f {
    public static final void a(int i, int i2, bea beaVar) {
        beaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(beaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new ok7(beaVar.a(), arrayList);
    }
}
