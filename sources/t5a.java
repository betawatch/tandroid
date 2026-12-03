// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t5a extends a14 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ x6a h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5a(x6a x6aVar, Context context, rtb rtbVar, boolean z, boolean z2, int i, zo9 zo9Var, int i2, int i3) {
        super(context, rtbVar, z, z2, false, true, i, zo9Var, i2, false);
        this.h0 = x6aVar;
        this.g0 = i3;
    }

    @Override // a14
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // a14
    public final boolean h(int i) {
        int i2;
        l6a l6aVar;
        x6a x6aVar = this.h0;
        SparseIntArray sparseIntArray = x6aVar.y0;
        if (x6aVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            x6aVar.R = !x6aVar.R;
            x6aVar.e0.setVisibility(8);
            a14 a14Var = x6aVar.d0[x6aVar.R ? 1 : 0];
            x6aVar.e0 = a14Var;
            a14Var.setVisibility(0);
            x6aVar.e0.x.setDrawable(getContext().getDrawable(x6aVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            x6aVar.e0.x.setContentDescription(of6.M0(x6aVar.R ? 2131754751 : 2131751153, null));
            x6aVar.B(true, false, false);
            x6aVar.s0.g1(0, 0);
            return true;
        }
        x04 x04Var = this.E;
        int i4 = ((x04Var == null || !this.b0) ? 0 : 1) + 1;
        if (x04Var != null && this.b0 && i == 1) {
            i2 = x6aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        x6aVar.u(i2, ol.M((i3 == 6 ? 7 : 0) - 2));
        x6aVar.e0.j(i, true);
        x6aVar.i0.K1 = true;
        x6aVar.v(null, true, true);
        o5a o5aVar = x6aVar.g0;
        if (o5aVar != null && (l6aVar = o5aVar.n) != null) {
            l6aVar.P1(null);
        }
        return true;
    }

    @Override // a14
    public final void i(x04 x04Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            x04Var.setScaleX(0.0f);
            x04Var.setScaleY(0.0f);
        }
    }
}
