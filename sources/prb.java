// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class prb extends c01 implements tqb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public prb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Mj));
    }

    @Override // tqb
    public final void updateColors() {
        b01 b01Var = this.d;
        if (b01Var != null) {
            try {
                int w0 = brb.w0(null, brb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    b01Var.setOuterColor(w0);
                    b01Var.invalidate();
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
