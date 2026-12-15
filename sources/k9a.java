// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k9a extends y14 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ paa h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(paa paaVar, Context context, cyb cybVar, boolean z, boolean z2, int i, wy9 wy9Var, int i2, int i3) {
        super(context, cybVar, z, z2, false, true, i, wy9Var, i2, false);
        this.h0 = paaVar;
        this.g0 = i3;
    }

    @Override // y14
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // y14
    public final boolean h(int i) {
        int i2;
        caa caaVar;
        paa paaVar = this.h0;
        SparseIntArray sparseIntArray = paaVar.y0;
        if (paaVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            paaVar.R = !paaVar.R;
            paaVar.e0.setVisibility(8);
            y14 y14Var = paaVar.d0[paaVar.R ? 1 : 0];
            paaVar.e0 = y14Var;
            y14Var.setVisibility(0);
            paaVar.e0.x.setDrawable(getContext().getDrawable(paaVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            paaVar.e0.x.setContentDescription(ki6.M0(paaVar.R ? 2131754751 : 2131751155, null));
            paaVar.B(true, false, false);
            paaVar.s0.g1(0, 0);
            return true;
        }
        v14 v14Var = this.E;
        int i4 = ((v14Var == null || !this.b0) ? 0 : 1) + 1;
        if (v14Var != null && this.b0 && i == 1) {
            i2 = paaVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        paaVar.u(i2, bm.M((i3 == 6 ? 7 : 0) - 2));
        paaVar.e0.j(i, true);
        paaVar.i0.K1 = true;
        paaVar.v(null, true, true);
        f9a f9aVar = paaVar.g0;
        if (f9aVar != null && (caaVar = f9aVar.n) != null) {
            caaVar.P1(null);
        }
        return true;
    }

    @Override // y14
    public final void i(v14 v14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            v14Var.setScaleX(0.0f);
            v14Var.setScaleY(0.0f);
        }
    }
}
