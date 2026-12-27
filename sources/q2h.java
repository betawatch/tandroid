// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class q2h {
    public static final void a(int i, int i2, ypa ypaVar) {
        ypaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(ypaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new mt7(ypaVar.a(), arrayList);
    }
}
