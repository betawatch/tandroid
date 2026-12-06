// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fwb extends g01 implements kvb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fwb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Kj));
    }

    @Override // kvb
    public final void updateColors() {
        f01 f01Var = this.d;
        if (f01Var != null) {
            try {
                int x0 = svb.x0(null, svb.Kj, false);
                if (x0 != this.e) {
                    this.e = x0;
                    f01Var.setOuterColor(x0);
                    f01Var.invalidate();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
