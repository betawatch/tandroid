// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class kub extends a01 implements ptb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kub(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.Mj));
    }

    @Override // ptb
    public final void updateColors() {
        zz0 zz0Var = this.d;
        if (zz0Var != null) {
            try {
                int w0 = xtb.w0(null, xtb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    zz0Var.setOuterColor(w0);
                    zz0Var.invalidate();
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
