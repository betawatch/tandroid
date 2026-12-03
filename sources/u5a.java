// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class u5a extends b14 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ y6a h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5a(y6a y6aVar, Context context, stb stbVar, boolean z, boolean z2, int i, zo9 zo9Var, int i2, int i3) {
        super(context, stbVar, z, z2, false, true, i, zo9Var, i2, false);
        this.h0 = y6aVar;
        this.g0 = i3;
    }

    @Override // b14
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // b14
    public final boolean h(int i) {
        int i2;
        m6a m6aVar;
        y6a y6aVar = this.h0;
        SparseIntArray sparseIntArray = y6aVar.y0;
        if (y6aVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            y6aVar.R = !y6aVar.R;
            y6aVar.e0.setVisibility(8);
            b14 b14Var = y6aVar.d0[y6aVar.R ? 1 : 0];
            y6aVar.e0 = b14Var;
            b14Var.setVisibility(0);
            y6aVar.e0.x.setDrawable(getContext().getDrawable(y6aVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            y6aVar.e0.x.setContentDescription(qf6.M0(y6aVar.R ? 2131754751 : 2131751153, null));
            y6aVar.B(true, false, false);
            y6aVar.s0.g1(0, 0);
            return true;
        }
        y04 y04Var = this.E;
        int i4 = ((y04Var == null || !this.b0) ? 0 : 1) + 1;
        if (y04Var != null && this.b0 && i == 1) {
            i2 = y6aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        y6aVar.u(i2, pl.M((i3 == 6 ? 7 : 0) - 2));
        y6aVar.e0.j(i, true);
        y6aVar.i0.K1 = true;
        y6aVar.v(null, true, true);
        p5a p5aVar = y6aVar.g0;
        if (p5aVar != null && (m6aVar = p5aVar.n) != null) {
            m6aVar.P1(null);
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
