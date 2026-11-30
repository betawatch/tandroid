// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ksb extends dz0 implements qrb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ksb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Mj));
    }

    @Override // qrb
    public final void updateColors() {
        cz0 cz0Var = this.d;
        if (cz0Var != null) {
            try {
                int w0 = xrb.w0(null, xrb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    cz0Var.setOuterColor(w0);
                    cz0Var.invalidate();
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
