// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pyb extends l01 implements vxb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pyb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.Ej));
    }

    @Override // vxb
    public final void updateColors() {
        k01 k01Var = this.d;
        if (k01Var != null) {
            try {
                int v0 = cyb.v0(null, cyb.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    k01Var.setOuterColor(v0);
                    k01Var.invalidate();
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }
}
