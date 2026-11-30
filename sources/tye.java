// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class tye {
    public static final void a(int i, int i2, bba bbaVar) {
        bbaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(bbaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new qh7(bbaVar.a(), arrayList);
    }
}
