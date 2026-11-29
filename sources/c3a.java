// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c3a extends c04 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ g4a h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3a(g4a g4aVar, Context context, wqb wqbVar, boolean z, boolean z2, int i, op9 op9Var, int i2, int i3) {
        super(context, wqbVar, z, z2, false, true, i, op9Var, i2, false);
        this.h0 = g4aVar;
        this.g0 = i3;
    }

    @Override // c04
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // c04
    public final boolean h(int i) {
        int i2;
        u3a u3aVar;
        g4a g4aVar = this.h0;
        SparseIntArray sparseIntArray = g4aVar.y0;
        if (g4aVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            g4aVar.R = !g4aVar.R;
            g4aVar.e0.setVisibility(8);
            c04 c04Var = g4aVar.d0[g4aVar.R ? 1 : 0];
            g4aVar.e0 = c04Var;
            c04Var.setVisibility(0);
            g4aVar.e0.x.setDrawable(getContext().getDrawable(g4aVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            g4aVar.e0.x.setContentDescription(nd6.M0(g4aVar.R ? 2131754751 : 2131751129, null));
            g4aVar.B(true, false, false);
            g4aVar.s0.g1(0, 0);
            return true;
        }
        zz3 zz3Var = this.E;
        int i4 = ((zz3Var == null || !this.b0) ? 0 : 1) + 1;
        if (zz3Var != null && this.b0 && i == 1) {
            i2 = g4aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        g4aVar.u(i2, hm.L((i3 == 6 ? 7 : 0) - 2));
        g4aVar.e0.j(i, true);
        g4aVar.i0.K1 = true;
        g4aVar.v(null, true, true);
        x2a x2aVar = g4aVar.g0;
        if (x2aVar != null && (u3aVar = x2aVar.n) != null) {
            u3aVar.K1(null);
        }
        return true;
    }

    @Override // c04
    public final void i(zz3 zz3Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            zz3Var.setScaleX(0.0f);
            zz3Var.setScaleY(0.0f);
        }
    }
}
