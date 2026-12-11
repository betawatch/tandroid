// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a8a extends i14 {
    public final /* synthetic */ int g0;
    public final /* synthetic */ e9a h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8a(e9a e9aVar, Context context, ewb ewbVar, boolean z, boolean z2, int i, nx9 nx9Var, int i2, int i3) {
        super(context, ewbVar, z, z2, false, true, i, nx9Var, i2, false);
        this.h0 = e9aVar;
        this.g0 = i3;
    }

    @Override // i14
    public final ColorFilter getEmojiColorFilter() {
        return this.h0.l1;
    }

    @Override // i14
    public final boolean h(int i) {
        int i2;
        s8a s8aVar;
        e9a e9aVar = this.h0;
        SparseIntArray sparseIntArray = e9aVar.y0;
        if (e9aVar.y1) {
            return false;
        }
        int i3 = this.g0;
        if (i3 == 4 && i == 0) {
            e9aVar.R = !e9aVar.R;
            e9aVar.e0.setVisibility(8);
            i14 i14Var = e9aVar.d0[e9aVar.R ? 1 : 0];
            e9aVar.e0 = i14Var;
            i14Var.setVisibility(0);
            e9aVar.e0.x.setDrawable(getContext().getDrawable(e9aVar.R ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            e9aVar.e0.x.setContentDescription(jh6.M0(e9aVar.R ? 2131754751 : 2131751155, null));
            e9aVar.B(true, false, false);
            e9aVar.s0.g1(0, 0);
            return true;
        }
        f14 f14Var = this.E;
        int i4 = ((f14Var == null || !this.b0) ? 0 : 1) + 1;
        if (f14Var != null && this.b0 && i == 1) {
            i2 = e9aVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        e9aVar.u(i2, am.M((i3 == 6 ? 7 : 0) - 2));
        e9aVar.e0.j(i, true);
        e9aVar.i0.K1 = true;
        e9aVar.v(null, true, true);
        v7a v7aVar = e9aVar.g0;
        if (v7aVar != null && (s8aVar = v7aVar.n) != null) {
            s8aVar.P1(null);
        }
        return true;
    }

    @Override // i14
    public final void i(f14 f14Var) {
        ValueAnimator valueAnimator = this.h0.W1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            f14Var.setScaleX(0.0f);
            f14Var.setScaleY(0.0f);
        }
    }
}
