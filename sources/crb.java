// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class crb extends dz0 implements hqb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Mj));
    }

    @Override // hqb
    public final void updateColors() {
        cz0 cz0Var = this.d;
        if (cz0Var != null) {
            try {
                int w0 = pqb.w0(null, pqb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    cz0Var.setOuterColor(w0);
                    cz0Var.invalidate();
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
