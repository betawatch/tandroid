// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class h9a extends x14 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ maa h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9a(maa maaVar, Context context, yxb yxbVar, boolean z, boolean z2, int i, ty9 ty9Var, int i2, int i3) {
        super(context, yxbVar, z, z2, false, true, i, ty9Var, i2, false);
        this.h0 = maaVar;
        this.g0 = i3;
    }

    @Override // x14
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // x14
    public final boolean h(int i) {
        int i2;
        z9a z9aVar;
        maa maaVar = this.h0;
        SparseIntArray sparseIntArray = maaVar.y0;
        if (maaVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            maaVar.R = !maaVar.R;
            maaVar.e0.setVisibility(8);
            x14 x14Var = maaVar.d0[maaVar.R ? 1 : 0];
            maaVar.e0 = x14Var;
            x14Var.setVisibility(0);
            maaVar.e0.x.setDrawable(getContext().getDrawable(maaVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            maaVar.e0.x.setContentDescription(hi6.M0(maaVar.R ? 2131754751 : 2131751155, null));
            maaVar.B(true, false, false);
            maaVar.s0.g1(0, 0);
            return true;
        }
        u14 u14Var = this.E;
        int i4 = ((u14Var == null || !this.b0) ? 0 : 1) + 1;
        if (u14Var != null && this.b0 && i == 1) {
            i2 = maaVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        maaVar.u(i2, bm.M((i3 == 6 ? 7 : 0) - 2));
        maaVar.e0.j(i, true);
        maaVar.i0.K1 = true;
        maaVar.v(null, true, true);
        c9a c9aVar = maaVar.g0;
        if (c9aVar != null && (z9aVar = c9aVar.n) != null) {
            z9aVar.P1(null);
        }
        return true;
    }

    @Override // x14
    public final void i(u14 u14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            u14Var.setScaleX(0.0f);
            u14Var.setScaleY(0.0f);
        }
    }
}
