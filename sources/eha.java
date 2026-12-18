// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class eha extends t44 {
    public final /* synthetic */ int j0;
    public final /* synthetic */ iia k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eha(iia iiaVar, Context context, f6c f6cVar, boolean z, boolean z2, int i, ay9 ay9Var, int i2, int i3) {
        super(context, f6cVar, z, z2, false, true, i, ay9Var, i2, false);
        this.k0 = iiaVar;
        this.j0 = i3;
    }

    @Override // t44
    public final ColorFilter getEmojiColorFilter() {
        return this.k0.o1;
    }

    @Override // t44
    public final boolean h(int i) {
        int i2;
        xha xhaVar;
        iia iiaVar = this.k0;
        SparseIntArray sparseIntArray = iiaVar.B0;
        if (iiaVar.B1) {
            return false;
        }
        int i3 = this.j0;
        if (i3 == 4 && i == 0) {
            iiaVar.U = !iiaVar.U;
            iiaVar.h0.setVisibility(8);
            t44 t44Var = iiaVar.g0[iiaVar.U ? 1 : 0];
            iiaVar.h0 = t44Var;
            t44Var.setVisibility(0);
            iiaVar.h0.x.setDrawable(getContext().getDrawable(iiaVar.U ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            iiaVar.h0.x.setContentDescription(on6.M0(iiaVar.U ? 2131754751 : 2131751155, null));
            iiaVar.A(true, false, false);
            iiaVar.v0.g1(0, 0);
            return true;
        }
        q44 q44Var = this.H;
        int i4 = ((q44Var == null || !this.e0) ? 0 : 1) + 1;
        if (q44Var != null && this.e0 && i == 1) {
            i2 = iiaVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        iiaVar.t(i2, cm.M((i3 == 6 ? 7 : 0) - 2));
        iiaVar.h0.j(i, true);
        iiaVar.l0.N1 = true;
        iiaVar.u(null, true, true);
        zga zgaVar = iiaVar.j0;
        if (zgaVar != null && (xhaVar = zgaVar.n) != null) {
            xhaVar.P1(null);
        }
        return true;
    }

    @Override // t44
    public final void i(q44 q44Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            q44Var.setScaleX(0.0f);
            q44Var.setScaleY(0.0f);
        }
    }
}
