// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class axb extends l01 implements fwb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public axb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Kj));
    }

    @Override // fwb
    public final void updateColors() {
        k01 k01Var = this.d;
        if (k01Var != null) {
            try {
                int x0 = nwb.x0(null, nwb.Kj, false);
                if (x0 != this.e) {
                    this.e = x0;
                    k01Var.setOuterColor(x0);
                    k01Var.invalidate();
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }
}
