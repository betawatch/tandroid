// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class f7f {
    public static final void a(int i, int i2, oha ohaVar) {
        ohaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(ohaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new ym7(ohaVar.a(), arrayList);
    }
}
