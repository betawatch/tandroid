// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b0a extends hz3 {
    public final /* synthetic */ int j0;
    public final /* synthetic */ d1a k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0a(d1a d1aVar, Context context, ave aveVar, boolean z, boolean z2, int i, iy9 iy9Var, int i2, int i3) {
        super(context, aveVar, z, z2, false, true, i, iy9Var, i2, false);
        this.k0 = d1aVar;
        this.j0 = i3;
    }

    @Override // hz3
    public final ColorFilter getEmojiColorFilter() {
        return this.k0.o1;
    }

    @Override // hz3
    public final boolean h(int i) {
        int i2;
        s0a s0aVar;
        d1a d1aVar = this.k0;
        SparseIntArray sparseIntArray = d1aVar.B0;
        if (d1aVar.B1) {
            return false;
        }
        int i3 = this.j0;
        if (i3 == 4 && i == 0) {
            d1aVar.U = !d1aVar.U;
            d1aVar.h0.setVisibility(8);
            hz3 hz3Var = d1aVar.g0[d1aVar.U ? 1 : 0];
            d1aVar.h0 = hz3Var;
            hz3Var.setVisibility(0);
            d1aVar.h0.x.setDrawable(getContext().getDrawable(d1aVar.U ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            d1aVar.h0.x.setContentDescription(md6.M0(d1aVar.U ? 2131754751 : 2131751119, null));
            d1aVar.A(true, false, false);
            d1aVar.v0.g1(0, 0);
            return true;
        }
        ez3 ez3Var = this.H;
        int i4 = ((ez3Var == null || !this.e0) ? 0 : 1) + 1;
        if (ez3Var != null && this.e0 && i == 1) {
            i2 = d1aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        d1aVar.t(i2, pm.M((i3 == 6 ? 7 : 0) - 2));
        d1aVar.h0.j(i, true);
        d1aVar.l0.N1 = true;
        d1aVar.u(null, true, true);
        wz9 wz9Var = d1aVar.j0;
        if (wz9Var != null && (s0aVar = wz9Var.n) != null) {
            s0aVar.R1(null);
        }
        return true;
    }

    @Override // hz3
    public final void i(ez3 ez3Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            ez3Var.setScaleX(0.0f);
            ez3Var.setScaleY(0.0f);
        }
    }
}
