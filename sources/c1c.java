// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class c1c extends i01 implements h0c {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1c(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.Ej));
    }

    @Override // h0c
    public final void updateColors() {
        h01 h01Var = this.d;
        if (h01Var != null) {
            try {
                int v0 = p0c.v0(null, p0c.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    h01Var.setOuterColor(v0);
                    h01Var.invalidate();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
