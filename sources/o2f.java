// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
