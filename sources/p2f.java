// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
