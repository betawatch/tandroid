// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class e5a extends f04 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ i6a h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5a(i6a i6aVar, Context context, atb atbVar, boolean z, boolean z2, int i, ko9 ko9Var, int i2, int i3) {
        super(context, atbVar, z, z2, false, true, i, ko9Var, i2, false);
        this.h0 = i6aVar;
        this.g0 = i3;
    }

    @Override // f04
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // f04
    public final boolean h(int i) {
        int i2;
        w5a w5aVar;
        i6a i6aVar = this.h0;
        SparseIntArray sparseIntArray = i6aVar.y0;
        if (i6aVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            i6aVar.R = !i6aVar.R;
            i6aVar.e0.setVisibility(8);
            f04 f04Var = i6aVar.d0[i6aVar.R ? 1 : 0];
            i6aVar.e0 = f04Var;
            f04Var.setVisibility(0);
            i6aVar.e0.x.setDrawable(getContext().getDrawable(i6aVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            i6aVar.e0.x.setContentDescription(ue6.M0(i6aVar.R ? 2131754751 : 2131751153, null));
            i6aVar.B(true, false, false);
            i6aVar.s0.g1(0, 0);
            return true;
        }
        c04 c04Var = this.E;
        int i4 = ((c04Var == null || !this.b0) ? 0 : 1) + 1;
        if (c04Var != null && this.b0 && i == 1) {
            i2 = i6aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        i6aVar.u(i2, gl.M((i3 == 6 ? 7 : 0) - 2));
        i6aVar.e0.j(i, true);
        i6aVar.i0.K1 = true;
        i6aVar.v(null, true, true);
        z4a z4aVar = i6aVar.g0;
        if (z4aVar != null && (w5aVar = z4aVar.n) != null) {
            w5aVar.O1(null);
        }
        return true;
    }

    @Override // f04
    public final void i(c04 c04Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            c04Var.setScaleX(0.0f);
            c04Var.setScaleY(0.0f);
        }
    }
}
