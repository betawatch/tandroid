// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.c0;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mve extends j01 implements tue {
    public int e;
    public final /* synthetic */ c0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mve(c0 c0Var, Context context) {
        super(context);
        this.f = c0Var;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.Ej));
    }

    @Override // tue
    public final void updateColors() {
        i01 i01Var = this.d;
        if (i01Var != null) {
            try {
                int v0 = ave.v0(null, ave.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    i01Var.setOuterColor(v0);
                    i01Var.invalidate();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
