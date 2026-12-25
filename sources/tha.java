// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tha extends y54 {
    public final /* synthetic */ int j0;
    public final /* synthetic */ xia k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tha(xia xiaVar, Context context, z6c z6cVar, boolean z, boolean z2, int i, qy9 qy9Var, int i2, int i3) {
        super(context, z6cVar, z, z2, false, true, i, qy9Var, i2, false);
        this.k0 = xiaVar;
        this.j0 = i3;
    }

    @Override // y54
    public final ColorFilter getEmojiColorFilter() {
        return this.k0.o1;
    }

    @Override // y54
    public final boolean h(int i) {
        int i2;
        mia miaVar;
        xia xiaVar = this.k0;
        SparseIntArray sparseIntArray = xiaVar.B0;
        if (xiaVar.B1) {
            return false;
        }
        int i3 = this.j0;
        if (i3 == 4 && i == 0) {
            xiaVar.U = !xiaVar.U;
            xiaVar.h0.setVisibility(8);
            y54 y54Var = xiaVar.g0[xiaVar.U ? 1 : 0];
            xiaVar.h0 = y54Var;
            y54Var.setVisibility(0);
            xiaVar.h0.x.setDrawable(getContext().getDrawable(xiaVar.U ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            xiaVar.h0.x.setContentDescription(uo6.M0(xiaVar.U ? 2131754751 : 2131751119, null));
            xiaVar.A(true, false, false);
            xiaVar.v0.g1(0, 0);
            return true;
        }
        v54 v54Var = this.H;
        int i4 = ((v54Var == null || !this.e0) ? 0 : 1) + 1;
        if (v54Var != null && this.e0 && i == 1) {
            i2 = xiaVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        xiaVar.t(i2, cn.M((i3 == 6 ? 7 : 0) - 2));
        xiaVar.h0.j(i, true);
        xiaVar.l0.N1 = true;
        xiaVar.u(null, true, true);
        oha ohaVar = xiaVar.j0;
        if (ohaVar != null && (miaVar = ohaVar.n) != null) {
            miaVar.R1(null);
        }
        return true;
    }

    @Override // y54
    public final void i(v54 v54Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            v54Var.setScaleX(0.0f);
            v54Var.setScaleY(0.0f);
        }
    }
}
