// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t34 extends x14 {
    public final /* synthetic */ o54 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t34(o54 o54Var, Context context, yxb yxbVar, boolean z, g24 g24Var, boolean z2) {
        super(context, yxbVar, true, false, true, z, 0, g24Var, cyb.u0(cyb.p6, yxbVar), z2);
        this.g0 = o54Var;
    }

    @Override // x14
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // x14
    public final void e() {
        o54 o54Var = this.g0;
        ArrayList arrayList = o54Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || lj7.s1(o54Var.d1).b4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        dlc.h(dlc.t0);
    }

    @Override // x14
    public final boolean g(c44 c44Var) {
        return c44Var.f || this.g0.q1.contains(Long.valueOf(c44Var.b.id));
    }

    @Override // x14
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // x14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        b54 b54Var;
        o54 o54Var = this.g0;
        ArrayList arrayList = o54Var.r1;
        y34 y34Var = o54Var.S;
        if (o54Var.g0) {
            return false;
        }
        o44 o44Var = o54Var.T;
        if (o44Var != null) {
            o44Var.E(null, true);
        }
        o24 o24Var = o54Var.W;
        if (o24Var != null && (b54Var = o24Var.r) != null) {
            b54Var.P1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(o54Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = k04.a;
            if (i < 8 && y34Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(y34Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<c44> emojipacks = o54Var.getEmojipacks();
            char[] cArr2 = k04.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((c44) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = y34Var.s;
                char[] cArr3 = k04.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = bm.M(-9.0f);
                if (num != null) {
                    o54Var.Q.H0();
                    o54Var.V(num.intValue());
                    o54Var.F(num.intValue(), i2);
                    o54Var.j(0, null);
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
            o54 o54Var = this.g0;
            View view = o54Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            o54Var.K.invalidate();
        }
    }
}
