// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jub extends a01 implements otb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jub(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Mj));
    }

    @Override // otb
    public final void updateColors() {
        zz0 zz0Var = this.d;
        if (zz0Var != null) {
            try {
                int w0 = wtb.w0(null, wtb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    zz0Var.setOuterColor(w0);
                    zz0Var.invalidate();
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }
}
