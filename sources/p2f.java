// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class p2f {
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
