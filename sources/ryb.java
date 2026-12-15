// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ryb extends l01 implements xxb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ryb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.Ej));
    }

    @Override // xxb
    public final void updateColors() {
        k01 k01Var = this.d;
        if (k01Var != null) {
            try {
                int v0 = eyb.v0(null, eyb.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    k01Var.setOuterColor(v0);
                    k01Var.invalidate();
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}
