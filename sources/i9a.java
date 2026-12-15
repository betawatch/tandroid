// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i9a extends y14 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ naa h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9a(naa naaVar, Context context, ayb aybVar, boolean z, boolean z2, int i, uy9 uy9Var, int i2, int i3) {
        super(context, aybVar, z, z2, false, true, i, uy9Var, i2, false);
        this.h0 = naaVar;
        this.g0 = i3;
    }

    @Override // y14
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // y14
    public final boolean h(int i) {
        int i2;
        aaa aaaVar;
        naa naaVar = this.h0;
        SparseIntArray sparseIntArray = naaVar.y0;
        if (naaVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            naaVar.R = !naaVar.R;
            naaVar.e0.setVisibility(8);
            y14 y14Var = naaVar.d0[naaVar.R ? 1 : 0];
            naaVar.e0 = y14Var;
            y14Var.setVisibility(0);
            naaVar.e0.x.setDrawable(getContext().getDrawable(naaVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            naaVar.e0.x.setContentDescription(ii6.M0(naaVar.R ? 2131754751 : 2131751155, null));
            naaVar.B(true, false, false);
            naaVar.s0.g1(0, 0);
            return true;
        }
        v14 v14Var = this.E;
        int i4 = ((v14Var == null || !this.b0) ? 0 : 1) + 1;
        if (v14Var != null && this.b0 && i == 1) {
            i2 = naaVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        naaVar.u(i2, bm.M((i3 == 6 ? 7 : 0) - 2));
        naaVar.e0.j(i, true);
        naaVar.i0.K1 = true;
        naaVar.v(null, true, true);
        d9a d9aVar = naaVar.g0;
        if (d9aVar != null && (aaaVar = d9aVar.n) != null) {
            aaaVar.P1(null);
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
