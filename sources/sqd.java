// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sqd extends u11 implements ypd {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sqd(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.Ej));
    }

    @Override // ypd
    public final void updateColors() {
        t11 t11Var = this.d;
        if (t11Var != null) {
            try {
                int v0 = fqd.v0(null, fqd.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    t11Var.setOuterColor(v0);
                    t11Var.invalidate();
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }
}
