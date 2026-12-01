// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d5a extends g04 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ h6a h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5a(h6a h6aVar, Context context, ysb ysbVar, boolean z, boolean z2, int i, iq9 iq9Var, int i2, int i3) {
        super(context, ysbVar, z, z2, false, true, i, iq9Var, i2, false);
        this.h0 = h6aVar;
        this.g0 = i3;
    }

    @Override // g04
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // g04
    public final boolean h(int i) {
        int i2;
        v5a v5aVar;
        h6a h6aVar = this.h0;
        SparseIntArray sparseIntArray = h6aVar.y0;
        if (h6aVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            h6aVar.R = !h6aVar.R;
            h6aVar.e0.setVisibility(8);
            g04 g04Var = h6aVar.d0[h6aVar.R ? 1 : 0];
            h6aVar.e0 = g04Var;
            g04Var.setVisibility(0);
            h6aVar.e0.x.setDrawable(getContext().getDrawable(h6aVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            h6aVar.e0.x.setContentDescription(ve6.M0(h6aVar.R ? 2131754751 : 2131751153, null));
            h6aVar.B(true, false, false);
            h6aVar.s0.g1(0, 0);
            return true;
        }
        d04 d04Var = this.E;
        int i4 = ((d04Var == null || !this.b0) ? 0 : 1) + 1;
        if (d04Var != null && this.b0 && i == 1) {
            i2 = h6aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        h6aVar.u(i2, gl.M((i3 == 6 ? 7 : 0) - 2));
        h6aVar.e0.j(i, true);
        h6aVar.i0.K1 = true;
        h6aVar.v(null, true, true);
        y4a y4aVar = h6aVar.g0;
        if (y4aVar != null && (v5aVar = y4aVar.n) != null) {
            v5aVar.O1(null);
        }
        return true;
    }

    @Override // g04
    public final void i(d04 d04Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            d04Var.setScaleX(0.0f);
            d04Var.setScaleY(0.0f);
        }
    }
}
