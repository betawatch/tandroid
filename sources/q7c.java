// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q7c extends z11 implements w6c {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7c(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.Ej));
    }

    @Override // w6c
    public final void updateColors() {
        y11 y11Var = this.d;
        if (y11Var != null) {
            try {
                int v0 = d7c.v0(null, d7c.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    y11Var.setOuterColor(v0);
                    y11Var.invalidate();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }
}
