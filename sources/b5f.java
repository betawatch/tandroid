// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class b5f {
    public static final void a(int i, int i2, gga ggaVar) {
        ggaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(ggaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new yl7(ggaVar.a(), arrayList);
    }
}
