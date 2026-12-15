// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class e9a extends v14 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ jaa h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9a(jaa jaaVar, Context context, rxb rxbVar, boolean z, boolean z2, int i, ty9 ty9Var, int i2, int i3) {
        super(context, rxbVar, z, z2, false, true, i, ty9Var, i2, false);
        this.h0 = jaaVar;
        this.g0 = i3;
    }

    @Override // v14
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // v14
    public final boolean h(int i) {
        int i2;
        w9a w9aVar;
        jaa jaaVar = this.h0;
        SparseIntArray sparseIntArray = jaaVar.y0;
        if (jaaVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            jaaVar.R = !jaaVar.R;
            jaaVar.e0.setVisibility(8);
            v14 v14Var = jaaVar.d0[jaaVar.R ? 1 : 0];
            jaaVar.e0 = v14Var;
            v14Var.setVisibility(0);
            jaaVar.e0.x.setDrawable(getContext().getDrawable(jaaVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            jaaVar.e0.x.setContentDescription(fi6.M0(jaaVar.R ? 2131754751 : 2131751155, null));
            jaaVar.B(true, false, false);
            jaaVar.s0.g1(0, 0);
            return true;
        }
        s14 s14Var = this.E;
        int i4 = ((s14Var == null || !this.b0) ? 0 : 1) + 1;
        if (s14Var != null && this.b0 && i == 1) {
            i2 = jaaVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        jaaVar.u(i2, bm.M((i3 == 6 ? 7 : 0) - 2));
        jaaVar.e0.j(i, true);
        jaaVar.i0.K1 = true;
        jaaVar.v(null, true, true);
        z8a z8aVar = jaaVar.g0;
        if (z8aVar != null && (w9aVar = z8aVar.n) != null) {
            w9aVar.P1(null);
        }
        return true;
    }

    @Override // v14
    public final void i(s14 s14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            s14Var.setScaleX(0.0f);
            s14Var.setScaleY(0.0f);
        }
    }
}
