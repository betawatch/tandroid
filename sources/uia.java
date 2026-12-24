// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uia extends a64 {
    public final /* synthetic */ int j0;
    public final /* synthetic */ xja k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uia(xja xjaVar, Context context, h8c h8cVar, boolean z, boolean z2, int i, aha ahaVar, int i2, int i3) {
        super(context, h8cVar, z, z2, false, true, i, ahaVar, i2, false);
        this.k0 = xjaVar;
        this.j0 = i3;
    }

    @Override // a64
    public final ColorFilter getEmojiColorFilter() {
        return this.k0.o1;
    }

    @Override // a64
    public final boolean h(int i) {
        int i2;
        mja mjaVar;
        xja xjaVar = this.k0;
        SparseIntArray sparseIntArray = xjaVar.B0;
        if (xjaVar.B1) {
            return false;
        }
        int i3 = this.j0;
        if (i3 == 4 && i == 0) {
            xjaVar.U = !xjaVar.U;
            xjaVar.h0.setVisibility(8);
            a64 a64Var = xjaVar.g0[xjaVar.U ? 1 : 0];
            xjaVar.h0 = a64Var;
            a64Var.setVisibility(0);
            xjaVar.h0.x.setDrawable(getContext().getDrawable(xjaVar.U ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            xjaVar.h0.x.setContentDescription(xo6.M0(xjaVar.U ? 2131754751 : 2131751119, null));
            xjaVar.A(true, false, false);
            xjaVar.v0.g1(0, 0);
            return true;
        }
        x54 x54Var = this.H;
        int i4 = ((x54Var == null || !this.e0) ? 0 : 1) + 1;
        if (x54Var != null && this.e0 && i == 1) {
            i2 = xjaVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        xjaVar.t(i2, cn.M((i3 == 6 ? 7 : 0) - 2));
        xjaVar.h0.j(i, true);
        xjaVar.l0.N1 = true;
        xjaVar.u(null, true, true);
        pia piaVar = xjaVar.j0;
        if (piaVar != null && (mjaVar = piaVar.n) != null) {
            mjaVar.Q1(null);
        }
        return true;
    }

    @Override // a64
    public final void i(x54 x54Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            x54Var.setScaleX(0.0f);
            x54Var.setScaleY(0.0f);
        }
    }
}
