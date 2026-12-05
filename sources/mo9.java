// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class mo9 {
    public final /* synthetic */ dp9 a;

    public mo9(dp9 dp9Var) {
        this.a = dp9Var;
    }

    public final void a(kl0 kl0Var) {
        dp9 dp9Var = this.a;
        ArrayList arrayList = dp9Var.t3;
        int indexOf = arrayList.indexOf(kl0Var);
        if (indexOf < 0 || !dp9.z3(kl0Var)) {
            return;
        }
        int S3 = dp9Var.S3(indexOf);
        if (S3 >= arrayList.size()) {
            S3 = arrayList.size() - 1;
        }
        rn9 rn9Var = dp9Var.R3;
        if (rn9Var != null) {
            rn9Var.d();
        }
        while (S3 >= indexOf) {
            arrayList.remove(S3);
            S3--;
        }
        kl0 kl0Var2 = null;
        kl0 kl0Var3 = indexOf > 0 ? (kl0) arrayList.get(indexOf - 1) : null;
        if (kl0Var3 != null && !kl0Var3.i && !dp9.z3(kl0Var3) && !dp9.G3(kl0Var3.b)) {
            kl0Var2 = kl0Var3;
        }
        if (arrayList.isEmpty()) {
            kl0Var2 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(kl0Var2);
        }
        dp9Var.g3.O(false);
        rn9 rn9Var2 = dp9Var.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        if (kl0Var2 != null) {
            dp9Var.post(new yn9(dp9Var, kl0Var2, (byte) 23));
        }
    }
}
