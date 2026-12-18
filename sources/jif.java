// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class jif {
    public static final void a(int i, int i2, opa opaVar) {
        opaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(opaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new ss7(opaVar.a(), arrayList);
    }
}
