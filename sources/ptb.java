// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ptb extends oz0 implements vsb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ptb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Mj));
    }

    @Override // vsb
    public final void updateColors() {
        nz0 nz0Var = this.d;
        if (nz0Var != null) {
            try {
                int w0 = ctb.w0(null, ctb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    nz0Var.setOuterColor(w0);
                    nz0Var.invalidate();
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }
}
