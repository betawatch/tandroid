// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b4a extends jz3 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ f5a h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4a(f5a f5aVar, Context context, trb trbVar, boolean z, boolean z2, int i, fp9 fp9Var, int i2, int i3) {
        super(context, trbVar, z, z2, false, true, i, fp9Var, i2, false);
        this.h0 = f5aVar;
        this.g0 = i3;
    }

    @Override // jz3
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // jz3
    public final boolean h(int i) {
        int i2;
        t4a t4aVar;
        f5a f5aVar = this.h0;
        SparseIntArray sparseIntArray = f5aVar.y0;
        if (f5aVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            f5aVar.R = !f5aVar.R;
            f5aVar.e0.setVisibility(8);
            jz3 jz3Var = f5aVar.d0[f5aVar.R ? 1 : 0];
            f5aVar.e0 = jz3Var;
            jz3Var.setVisibility(0);
            f5aVar.e0.x.setDrawable(getContext().getDrawable(f5aVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            f5aVar.e0.x.setContentDescription(xd6.M0(f5aVar.R ? 2131754751 : 2131751153, null));
            f5aVar.B(true, false, false);
            f5aVar.s0.g1(0, 0);
            return true;
        }
        gz3 gz3Var = this.E;
        int i4 = ((gz3Var == null || !this.b0) ? 0 : 1) + 1;
        if (gz3Var != null && this.b0 && i == 1) {
            i2 = f5aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        f5aVar.u(i2, hl.M((i3 == 6 ? 7 : 0) - 2));
        f5aVar.e0.j(i, true);
        f5aVar.i0.K1 = true;
        f5aVar.v(null, true, true);
        w3a w3aVar = f5aVar.g0;
        if (w3aVar != null && (t4aVar = w3aVar.n) != null) {
            t4aVar.L1(null);
        }
        return true;
    }

    @Override // jz3
    public final void i(gz3 gz3Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            gz3Var.setScaleX(0.0f);
            gz3Var.setScaleY(0.0f);
        }
    }
}
