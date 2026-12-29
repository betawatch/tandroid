// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.c0;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lme extends u01 implements rle {
    public int e;
    public final /* synthetic */ c0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lme(c0 c0Var, Context context) {
        super(context);
        this.f = c0Var;
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.Ej));
    }

    @Override // rle
    public final void updateColors() {
        t01 t01Var = this.d;
        if (t01Var != null) {
            try {
                int v0 = yle.v0(null, yle.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    t01Var.setOuterColor(v0);
                    t01Var.invalidate();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
