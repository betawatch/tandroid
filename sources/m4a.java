// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m4a extends x04 {
    public final /* synthetic */ int j0;
    public final /* synthetic */ q5a k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4a(q5a q5aVar, Context context, wue wueVar, boolean z, boolean z2, int i, s2a s2aVar, int i2, int i3) {
        super(context, wueVar, z, z2, false, true, i, s2aVar, i2, false);
        this.k0 = q5aVar;
        this.j0 = i3;
    }

    @Override // x04
    public final ColorFilter getEmojiColorFilter() {
        return this.k0.o1;
    }

    @Override // x04
    public final boolean h(int i) {
        int i2;
        f5a f5aVar;
        q5a q5aVar = this.k0;
        SparseIntArray sparseIntArray = q5aVar.B0;
        if (q5aVar.B1) {
            return false;
        }
        int i3 = this.j0;
        if (i3 == 4 && i == 0) {
            q5aVar.U = !q5aVar.U;
            q5aVar.h0.setVisibility(8);
            x04 x04Var = q5aVar.g0[q5aVar.U ? 1 : 0];
            q5aVar.h0 = x04Var;
            x04Var.setVisibility(0);
            q5aVar.h0.x.setDrawable(getContext().getDrawable(q5aVar.U ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            q5aVar.h0.x.setContentDescription(rf6.M0(q5aVar.U ? 2131754751 : 2131751119, null));
            q5aVar.A(true, false, false);
            q5aVar.v0.g1(0, 0);
            return true;
        }
        u04 u04Var = this.H;
        int i4 = ((u04Var == null || !this.e0) ? 0 : 1) + 1;
        if (u04Var != null && this.e0 && i == 1) {
            i2 = q5aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        q5aVar.t(i2, pm.M((i3 == 6 ? 7 : 0) - 2));
        q5aVar.h0.j(i, true);
        q5aVar.l0.N1 = true;
        q5aVar.u(null, true, true);
        h4a h4aVar = q5aVar.j0;
        if (h4aVar != null && (f5aVar = h4aVar.n) != null) {
            f5aVar.R1(null);
        }
        return true;
    }

    @Override // x04
    public final void i(u04 u04Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            u04Var.setScaleX(0.0f);
            u04Var.setScaleY(0.0f);
        }
    }
}
