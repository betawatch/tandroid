// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class naa extends r24 {
    public final /* synthetic */ int j0;
    public final /* synthetic */ qba k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public naa(qba qbaVar, Context context, ule uleVar, boolean z, boolean z2, int i, t8a t8aVar, int i2, int i3) {
        super(context, uleVar, z, z2, false, true, i, t8aVar, i2, false);
        this.k0 = qbaVar;
        this.j0 = i3;
    }

    @Override // r24
    public final ColorFilter getEmojiColorFilter() {
        return this.k0.o1;
    }

    @Override // r24
    public final boolean h(int i) {
        int i2;
        fba fbaVar;
        qba qbaVar = this.k0;
        SparseIntArray sparseIntArray = qbaVar.B0;
        if (qbaVar.B1) {
            return false;
        }
        int i3 = this.j0;
        if (i3 == 4 && i == 0) {
            qbaVar.U = !qbaVar.U;
            qbaVar.h0.setVisibility(8);
            r24 r24Var = qbaVar.g0[qbaVar.U ? 1 : 0];
            qbaVar.h0 = r24Var;
            r24Var.setVisibility(0);
            qbaVar.h0.x.setDrawable(getContext().getDrawable(qbaVar.U ? R.drawable.msg_emoji_stickers : R.drawable.msg_emoji_smiles));
            qbaVar.h0.x.setContentDescription(fj6.M0(qbaVar.U ? 2131754751 : 2131751119, null));
            qbaVar.A(true, false, false);
            qbaVar.v0.g1(0, 0);
            return true;
        }
        o24 o24Var = this.H;
        int i4 = ((o24Var == null || !this.e0) ? 0 : 1) + 1;
        if (o24Var != null && this.e0 && i == 1) {
            i2 = qbaVar.n;
        } else {
            if ((i3 != 4 || i != 0) && i > 0) {
                int i5 = i - i4;
                if (sparseIntArray.indexOfKey(i5) >= 0) {
                    i2 = sparseIntArray.get(i5);
                }
            }
            i2 = 0;
        }
        qbaVar.t(i2, nm.M((i3 == 6 ? 7 : 0) - 2));
        qbaVar.h0.j(i, true);
        qbaVar.l0.N1 = true;
        qbaVar.u(null, true, true);
        iaa iaaVar = qbaVar.j0;
        if (iaaVar != null && (fbaVar = iaaVar.n) != null) {
            fbaVar.R1(null);
        }
        return true;
    }

    @Override // r24
    public final void i(o24 o24Var) {
        ValueAnimator valueAnimator = this.k0.Z1;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            o24Var.setScaleX(0.0f);
            o24Var.setScaleY(0.0f);
        }
    }
}
