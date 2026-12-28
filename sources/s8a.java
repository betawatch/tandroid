// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s8a extends q24 {
    public final /* synthetic */ int j0;
    public final /* synthetic */ v9a k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8a(v9a v9aVar, Context context, wie wieVar, boolean z, boolean z2, int i, or9 or9Var, int i2, int i3) {
        super(context, wieVar, z, z2, false, true, i, or9Var, i2, false);
        this.k0 = v9aVar;
        this.j0 = i3;
    }

    @Override // q24
    public final ColorFilter getEmojiColorFilter() {
        return this.k0.o1;
    }

    @Override // q24
    public final boolean h(int i) {
        int i2;
        k9a k9aVar;
        v9a v9aVar = this.k0;
        SparseIntArray sparseIntArray = v9aVar.B0;
        if (v9aVar.B1) {
            return false;
        }
        int i3 = this.j0;
        if (i3 == 4 && i == 0) {
            v9aVar.U = !v9aVar.U;
            v9aVar.h0.setVisibility(8);
            q24 q24Var = v9aVar.g0[v9aVar.U ? 1 : 0];
            v9aVar.h0 = q24Var;
            q24Var.setVisibility(0);
            v9aVar.h0.x.setDrawable(getContext().getDrawable(v9aVar.U ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            v9aVar.h0.x.setContentDescription(ki6.M0(v9aVar.U ? 2131754751 : 2131751119, null));
            v9aVar.A(true, false, false);
            v9aVar.v0.g1(0, 0);
            return true;
        }
        n24 n24Var = this.H;
        int i4 = ((n24Var == null || !this.e0) ? 0 : 1) + 1;
        if (n24Var != null && this.e0 && i == 1) {
            i2 = v9aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        v9aVar.t(i2, nm.M((i3 == 6 ? 7 : 0) - 2));
        v9aVar.h0.j(i, true);
        v9aVar.l0.N1 = true;
        v9aVar.u(null, true, true);
        n8a n8aVar = v9aVar.j0;
        if (n8aVar != null && (k9aVar = n8aVar.n) != null) {
            k9aVar.R1(null);
        }
        return true;
    }

    @Override // q24
    public final void i(n24 n24Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            n24Var.setScaleX(0.0f);
            n24Var.setScaleY(0.0f);
        }
    }
}
