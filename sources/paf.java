// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class paf {
    public static final void a(int i, int i2, nja njaVar) {
        njaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(njaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new do7(njaVar.a(), arrayList);
    }
}
