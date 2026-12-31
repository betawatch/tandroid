// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class u6i {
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
        throw new wj7(hcaVar.a(), arrayList);
    }
}
