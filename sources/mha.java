// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mha extends t54 {
    public final /* synthetic */ int j0;
    public final /* synthetic */ pia k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mha(pia piaVar, Context context, bqd bqdVar, boolean z, boolean z2, int i, wz9 wz9Var, int i2, int i3) {
        super(context, bqdVar, z, z2, false, true, i, wz9Var, i2, false);
        this.k0 = piaVar;
        this.j0 = i3;
    }

    @Override // t54
    public final ColorFilter getEmojiColorFilter() {
        return this.k0.o1;
    }

    @Override // t54
    public final boolean h(int i) {
        int i2;
        eia eiaVar;
        pia piaVar = this.k0;
        SparseIntArray sparseIntArray = piaVar.B0;
        if (piaVar.B1) {
            return false;
        }
        int i3 = this.j0;
        if (i3 == 4 && i == 0) {
            piaVar.U = !piaVar.U;
            piaVar.h0.setVisibility(8);
            t54 t54Var = piaVar.g0[piaVar.U ? 1 : 0];
            piaVar.h0 = t54Var;
            t54Var.setVisibility(0);
            piaVar.h0.x.setDrawable(getContext().getDrawable(piaVar.U ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            piaVar.h0.x.setContentDescription(oo6.M0(piaVar.U ? 2131754751 : 2131751119, null));
            piaVar.A(true, false, false);
            piaVar.v0.g1(0, 0);
            return true;
        }
        q54 q54Var = this.H;
        int i4 = ((q54Var == null || !this.e0) ? 0 : 1) + 1;
        if (q54Var != null && this.e0 && i == 1) {
            i2 = piaVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        piaVar.t(i2, an.M((i3 == 6 ? 7 : 0) - 2));
        piaVar.h0.j(i, true);
        piaVar.l0.N1 = true;
        piaVar.u(null, true, true);
        hha hhaVar = piaVar.j0;
        if (hhaVar != null && (eiaVar = hhaVar.n) != null) {
            eiaVar.R1(null);
        }
        return true;
    }

    @Override // t54
    public final void i(q54 q54Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            q54Var.setScaleX(0.0f);
            q54Var.setScaleY(0.0f);
        }
    }
}
