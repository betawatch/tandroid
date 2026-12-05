// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c7a extends b14 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ g8a h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7a(g8a g8aVar, Context context, hvb hvbVar, boolean z, boolean z2, int i, r3a r3aVar, int i2, int i3) {
        super(context, hvbVar, z, z2, false, true, i, r3aVar, i2, false);
        this.h0 = g8aVar;
        this.g0 = i3;
    }

    @Override // b14
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // b14
    public final boolean h(int i) {
        int i2;
        u7a u7aVar;
        g8a g8aVar = this.h0;
        SparseIntArray sparseIntArray = g8aVar.y0;
        if (g8aVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            g8aVar.R = !g8aVar.R;
            g8aVar.e0.setVisibility(8);
            b14 b14Var = g8aVar.d0[g8aVar.R ? 1 : 0];
            g8aVar.e0 = b14Var;
            b14Var.setVisibility(0);
            g8aVar.e0.x.setDrawable(getContext().getDrawable(g8aVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            g8aVar.e0.x.setContentDescription(ag6.M0(g8aVar.R ? 2131754751 : 2131751153, null));
            g8aVar.B(true, false, false);
            g8aVar.s0.g1(0, 0);
            return true;
        }
        y04 y04Var = this.E;
        int i4 = ((y04Var == null || !this.b0) ? 0 : 1) + 1;
        if (y04Var != null && this.b0 && i == 1) {
            i2 = g8aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        g8aVar.u(i2, pl.M((i3 == 6 ? 7 : 0) - 2));
        g8aVar.e0.j(i, true);
        g8aVar.i0.K1 = true;
        g8aVar.v(null, true, true);
        x6a x6aVar = g8aVar.g0;
        if (x6aVar != null && (u7aVar = x6aVar.n) != null) {
            u7aVar.O1(null);
        }
        return true;
    }

    @Override // b14
    public final void i(y04 y04Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            y04Var.setScaleX(0.0f);
            y04Var.setScaleY(0.0f);
        }
    }
}
