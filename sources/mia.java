// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mia extends u54 {
    public final /* synthetic */ int j0;
    public final /* synthetic */ pja k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mia(pja pjaVar, Context context, krd krdVar, boolean z, boolean z2, int i, wy9 wy9Var, int i2, int i3) {
        super(context, krdVar, z, z2, false, true, i, wy9Var, i2, false);
        this.k0 = pjaVar;
        this.j0 = i3;
    }

    @Override // u54
    public final ColorFilter getEmojiColorFilter() {
        return this.k0.o1;
    }

    @Override // u54
    public final boolean h(int i) {
        int i2;
        eja ejaVar;
        pja pjaVar = this.k0;
        SparseIntArray sparseIntArray = pjaVar.B0;
        if (pjaVar.B1) {
            return false;
        }
        int i3 = this.j0;
        if (i3 == 4 && i == 0) {
            pjaVar.U = !pjaVar.U;
            pjaVar.h0.setVisibility(8);
            u54 u54Var = pjaVar.g0[pjaVar.U ? 1 : 0];
            pjaVar.h0 = u54Var;
            u54Var.setVisibility(0);
            pjaVar.h0.x.setDrawable(getContext().getDrawable(pjaVar.U ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            pjaVar.h0.x.setContentDescription(qo6.M0(pjaVar.U ? 2131754751 : 2131751119, null));
            pjaVar.A(true, false, false);
            pjaVar.v0.g1(0, 0);
            return true;
        }
        r54 r54Var = this.H;
        int i4 = ((r54Var == null || !this.e0) ? 0 : 1) + 1;
        if (r54Var != null && this.e0 && i == 1) {
            i2 = pjaVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        pjaVar.t(i2, an.M((i3 == 6 ? 7 : 0) - 2));
        pjaVar.h0.j(i, true);
        pjaVar.l0.N1 = true;
        pjaVar.u(null, true, true);
        hia hiaVar = pjaVar.j0;
        if (hiaVar != null && (ejaVar = hiaVar.n) != null) {
            ejaVar.R1(null);
        }
        return true;
    }

    @Override // u54
    public final void i(r54 r54Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            r54Var.setScaleX(0.0f);
            r54Var.setScaleY(0.0f);
        }
    }
}
