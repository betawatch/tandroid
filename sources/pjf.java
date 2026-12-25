// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class pjf {
    public static final void a(int i, int i2, fqa fqaVar) {
        fqaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(fqaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new qt7(fqaVar.a(), arrayList);
    }
}
