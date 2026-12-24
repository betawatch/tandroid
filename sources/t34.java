// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class t34 extends x14 {
    public final /* synthetic */ n54 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t34(n54 n54Var, Context context, k0c k0cVar, boolean z, g24 g24Var, boolean z2) {
        super(context, k0cVar, true, false, true, z, 0, g24Var, p0c.u0(p0c.p6, k0cVar), z2);
        this.g0 = n54Var;
    }

    @Override // x14
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // x14
    public final void e() {
        n54 n54Var = this.g0;
        ArrayList arrayList = n54Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || pk7.u1(n54Var.d1).b4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        znc.h(znc.t0);
    }

    @Override // x14
    public final boolean g(b44 b44Var) {
        return b44Var.f || this.g0.q1.contains(Long.valueOf(b44Var.b.id));
    }

    @Override // x14
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.e2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // x14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        a54 a54Var;
        n54 n54Var = this.g0;
        ArrayList arrayList = n54Var.r1;
        y34 y34Var = n54Var.S;
        if (n54Var.g0) {
            return false;
        }
        n44 n44Var = n54Var.T;
        if (n44Var != null) {
            n44Var.E(null, true);
        }
        o24 o24Var = n54Var.W;
        if (o24Var != null && (a54Var = o24Var.r) != null) {
            a54Var.Q1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(n54Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = l04.a;
            if (i < 8 && y34Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(y34Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<b44> emojipacks = n54Var.getEmojipacks();
            char[] cArr2 = l04.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((b44) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = y34Var.s;
                char[] cArr3 = l04.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = bm.M(-9.0f);
                if (num != null) {
                    n54Var.Q.I0();
                    n54Var.U(num.intValue());
                    n54Var.E(num.intValue(), i2);
                    n54Var.j(0, null);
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
            n54 n54Var = this.g0;
            View view = n54Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            n54Var.K.invalidate();
        }
    }
}
