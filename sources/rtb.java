// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class rtb extends oz0 implements xsb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rtb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.Mj));
    }

    @Override // xsb
    public final void updateColors() {
        nz0 nz0Var = this.d;
        if (nz0Var != null) {
            try {
                int w0 = etb.w0(null, etb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    nz0Var.setOuterColor(w0);
                    nz0Var.invalidate();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
