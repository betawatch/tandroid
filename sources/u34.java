// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class u34 extends y14 {
    public final /* synthetic */ p54 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u34(p54 p54Var, Context context, cyb cybVar, boolean z, h24 h24Var, boolean z2) {
        super(context, cybVar, true, false, true, z, 0, h24Var, gyb.u0(gyb.p6, cybVar), z2);
        this.g0 = p54Var;
    }

    @Override // y14
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // y14
    public final void e() {
        p54 p54Var = this.g0;
        ArrayList arrayList = p54Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || oj7.s1(p54Var.d1).b4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        ilc.h(ilc.t0);
    }

    @Override // y14
    public final boolean g(d44 d44Var) {
        return d44Var.f || this.g0.q1.contains(Long.valueOf(d44Var.b.id));
    }

    @Override // y14
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // y14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        c54 c54Var;
        p54 p54Var = this.g0;
        ArrayList arrayList = p54Var.r1;
        z34 z34Var = p54Var.S;
        if (p54Var.g0) {
            return false;
        }
        p44 p44Var = p54Var.T;
        if (p44Var != null) {
            p44Var.E(null, true);
        }
        p24 p24Var = p54Var.W;
        if (p24Var != null && (c54Var = p24Var.r) != null) {
            c54Var.P1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(p54Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = l04.a;
            if (i < 8 && z34Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(z34Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<d44> emojipacks = p54Var.getEmojipacks();
            char[] cArr2 = l04.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((d44) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = z34Var.s;
                char[] cArr3 = l04.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = bm.M(-9.0f);
                if (num != null) {
                    p54Var.Q.H0();
                    p54Var.V(num.intValue());
                    p54Var.F(num.intValue(), i2);
                    p54Var.j(0, null);
                }
                return true;
            }
        }
        i2 = 0;
        if (num != null) {
        }
        return true;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            p54 p54Var = this.g0;
            View view = p54Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            p54Var.K.invalidate();
        }
    }
}
