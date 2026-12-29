// default package

import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ss8 implements Comparator {
    public final /* synthetic */ at8 a;

    public ss8(at8 at8Var) {
        this.a = at8Var;
    }

    public final int a(zs8 zs8Var) {
        gmc gmcVar = this.a.r1;
        int size = gmcVar.answers.size();
        for (int i = 0; i < size; i++) {
            if (Arrays.equals(gmcVar.answers.get(i).option, zs8Var.d)) {
                return i;
            }
        }
        return 0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int a = a((zs8) obj);
        int a2 = a((zs8) obj2);
        if (a > a2) {
            return 1;
        }
        return a < a2 ? -1 : 0;
    }
}
