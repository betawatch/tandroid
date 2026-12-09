// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h8a extends k14 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ m9a h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8a(m9a m9aVar, Context context, iwb iwbVar, boolean z, boolean z2, int i, wx9 wx9Var, int i2, int i3) {
        super(context, iwbVar, z, z2, false, true, i, wx9Var, i2, false);
        this.h0 = m9aVar;
        this.g0 = i3;
    }

    @Override // k14
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // k14
    public final boolean h(int i) {
        int i2;
        a9a a9aVar;
        m9a m9aVar = this.h0;
        SparseIntArray sparseIntArray = m9aVar.y0;
        if (m9aVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            m9aVar.R = !m9aVar.R;
            m9aVar.e0.setVisibility(8);
            k14 k14Var = m9aVar.d0[m9aVar.R ? 1 : 0];
            m9aVar.e0 = k14Var;
            k14Var.setVisibility(0);
            m9aVar.e0.x.setDrawable(getContext().getDrawable(m9aVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            m9aVar.e0.x.setContentDescription(kh6.M0(m9aVar.R ? 2131754751 : 2131751154, null));
            m9aVar.B(true, false, false);
            m9aVar.s0.g1(0, 0);
            return true;
        }
        h14 h14Var = this.E;
        int i4 = ((h14Var == null || !this.b0) ? 0 : 1) + 1;
        if (h14Var != null && this.b0 && i == 1) {
            i2 = m9aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        m9aVar.u(i2, bm.M((i3 == 6 ? 7 : 0) - 2));
        m9aVar.e0.j(i, true);
        m9aVar.i0.K1 = true;
        m9aVar.v(null, true, true);
        c8a c8aVar = m9aVar.g0;
        if (c8aVar != null && (a9aVar = c8aVar.n) != null) {
            a9aVar.P1(null);
        }
        return true;
    }

    @Override // k14
    public final void i(h14 h14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            h14Var.setScaleX(0.0f);
            h14Var.setScaleY(0.0f);
        }
    }
}
