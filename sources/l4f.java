// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class l4f {
    public static final void a(int i, int i2, ifa ifaVar) {
        ifaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(ifaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new zk7(ifaVar.a(), arrayList);
    }
}
