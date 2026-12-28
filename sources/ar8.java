// default package

import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ar8 implements Comparator {
    public final /* synthetic */ ir8 a;

    public ar8(ir8 ir8Var) {
        this.a = ir8Var;
    }

    public final int a(hr8 hr8Var) {
        ojc ojcVar = this.a.r1;
        int size = ojcVar.answers.size();
        for (int i = 0; i < size; i++) {
            if (Arrays.equals(ojcVar.answers.get(i).option, hr8Var.d)) {
                return i;
            }
        }
        return 0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int a = a((hr8) obj);
        int a2 = a((hr8) obj2);
        if (a > a2) {
            return 1;
        }
        return a < a2 ? -1 : 0;
    }
}
