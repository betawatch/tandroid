// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class u2a extends gz3 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ y3a h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2a(y3a y3aVar, Context context, kqb kqbVar, boolean z, boolean z2, int i, ep9 ep9Var, int i2, int i3) {
        super(context, kqbVar, z, z2, false, true, i, ep9Var, i2, false);
        this.h0 = y3aVar;
        this.g0 = i3;
    }

    @Override // gz3
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // gz3
    public final boolean h(int i) {
        int i2;
        m3a m3aVar;
        y3a y3aVar = this.h0;
        SparseIntArray sparseIntArray = y3aVar.y0;
        if (y3aVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            y3aVar.R = !y3aVar.R;
            y3aVar.e0.setVisibility(8);
            gz3 gz3Var = y3aVar.d0[y3aVar.R ? 1 : 0];
            y3aVar.e0 = gz3Var;
            gz3Var.setVisibility(0);
            y3aVar.e0.x.setDrawable(getContext().getDrawable(y3aVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            y3aVar.e0.x.setContentDescription(sc6.M0(y3aVar.R ? 2131754751 : 2131751153, null));
            y3aVar.B(true, false, false);
            y3aVar.s0.g1(0, 0);
            return true;
        }
        dz3 dz3Var = this.E;
        int i4 = ((dz3Var == null || !this.b0) ? 0 : 1) + 1;
        if (dz3Var != null && this.b0 && i == 1) {
            i2 = y3aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        y3aVar.u(i2, gl.M((i3 == 6 ? 7 : 0) - 2));
        y3aVar.e0.j(i, true);
        y3aVar.i0.K1 = true;
        y3aVar.v(null, true, true);
        p2a p2aVar = y3aVar.g0;
        if (p2aVar != null && (m3aVar = p2aVar.n) != null) {
            m3aVar.L1(null);
        }
        return true;
    }

    @Override // gz3
    public final void i(dz3 dz3Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            dz3Var.setScaleX(0.0f);
            dz3Var.setScaleY(0.0f);
        }
    }
}
