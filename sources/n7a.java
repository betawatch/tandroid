// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n7a extends f14 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ r8a h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7a(r8a r8aVar, Context context, nvb nvbVar, boolean z, boolean z2, int i, b4a b4aVar, int i2, int i3) {
        super(context, nvbVar, z, z2, false, true, i, b4aVar, i2, false);
        this.h0 = r8aVar;
        this.g0 = i3;
    }

    @Override // f14
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // f14
    public final boolean h(int i) {
        int i2;
        f8a f8aVar;
        r8a r8aVar = this.h0;
        SparseIntArray sparseIntArray = r8aVar.y0;
        if (r8aVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            r8aVar.R = !r8aVar.R;
            r8aVar.e0.setVisibility(8);
            f14 f14Var = r8aVar.d0[r8aVar.R ? 1 : 0];
            r8aVar.e0 = f14Var;
            f14Var.setVisibility(0);
            r8aVar.e0.x.setDrawable(getContext().getDrawable(r8aVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            r8aVar.e0.x.setContentDescription(fg6.M0(r8aVar.R ? 2131754751 : 2131751154, null));
            r8aVar.B(true, false, false);
            r8aVar.s0.g1(0, 0);
            return true;
        }
        c14 c14Var = this.E;
        int i4 = ((c14Var == null || !this.b0) ? 0 : 1) + 1;
        if (c14Var != null && this.b0 && i == 1) {
            i2 = r8aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        r8aVar.u(i2, ul.M((i3 == 6 ? 7 : 0) - 2));
        r8aVar.e0.j(i, true);
        r8aVar.i0.K1 = true;
        r8aVar.v(null, true, true);
        i7a i7aVar = r8aVar.g0;
        if (i7aVar != null && (f8aVar = i7aVar.n) != null) {
            f8aVar.P1(null);
        }
        return true;
    }

    @Override // f14
    public final void i(c14 c14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            c14Var.setScaleX(0.0f);
            c14Var.setScaleY(0.0f);
        }
    }
}
