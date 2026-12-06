// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class p4f {
    public static final void a(int i, int i2, tfa tfaVar) {
        tfaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(tfaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new fl7(tfaVar.a(), arrayList);
    }
}
