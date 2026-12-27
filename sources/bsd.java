// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bsd extends v11 implements hrd {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bsd(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.Ej));
    }

    @Override // hrd
    public final void updateColors() {
        u11 u11Var = this.d;
        if (u11Var != null) {
            try {
                int v0 = ord.v0(null, ord.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    u11Var.setOuterColor(v0);
                    u11Var.invalidate();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
