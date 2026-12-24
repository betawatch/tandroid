// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fba extends x14 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ jca h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fba(jca jcaVar, Context context, k0c k0cVar, boolean z, boolean z2, int i, ay9 ay9Var, int i2, int i3) {
        super(context, k0cVar, z, z2, false, true, i, ay9Var, i2, false);
        this.h0 = jcaVar;
        this.g0 = i3;
    }

    @Override // x14
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // x14
    public final boolean h(int i) {
        int i2;
        xba xbaVar;
        jca jcaVar = this.h0;
        SparseIntArray sparseIntArray = jcaVar.y0;
        if (jcaVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            jcaVar.R = !jcaVar.R;
            jcaVar.e0.setVisibility(8);
            x14 x14Var = jcaVar.d0[jcaVar.R ? 1 : 0];
            jcaVar.e0 = x14Var;
            x14Var.setVisibility(0);
            jcaVar.e0.x.setDrawable(getContext().getDrawable(jcaVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            jcaVar.e0.x.setContentDescription(wi6.M0(jcaVar.R ? 2131754751 : 2131751152, null));
            jcaVar.A(true, false, false);
            jcaVar.s0.g1(0, 0);
            return true;
        }
        u14 u14Var = this.E;
        int i4 = ((u14Var == null || !this.b0) ? 0 : 1) + 1;
        if (u14Var != null && this.b0 && i == 1) {
            i2 = jcaVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        jcaVar.t(i2, bm.M((i3 == 6 ? 7 : 0) - 2));
        jcaVar.e0.j(i, true);
        jcaVar.i0.K1 = true;
        jcaVar.u(null, true, true);
        aba abaVar = jcaVar.g0;
        if (abaVar != null && (xbaVar = abaVar.n) != null) {
            xbaVar.Q1(null);
        }
        return true;
    }

    @Override // x14
    public final void i(u14 u14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            u14Var.setScaleX(0.0f);
            u14Var.setScaleY(0.0f);
        }
    }
}
