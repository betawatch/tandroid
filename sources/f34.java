// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f34 extends k14 {
    public final /* synthetic */ a54 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f34(a54 a54Var, Context context, iwb iwbVar, boolean z, t14 t14Var, boolean z2) {
        super(context, iwbVar, true, false, true, z, 0, t14Var, nwb.w0(nwb.v6, iwbVar), z2);
        this.g0 = a54Var;
    }

    @Override // k14
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // k14
    public final void e() {
        a54 a54Var = this.g0;
        ArrayList arrayList = a54Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || xi7.s1(a54Var.d1).b4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        njc.h(njc.t0);
    }

    @Override // k14
    public final boolean g(o34 o34Var) {
        return o34Var.f || this.g0.q1.contains(Long.valueOf(o34Var.b.id));
    }

    @Override // k14
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // k14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        n44 n44Var;
        a54 a54Var = this.g0;
        ArrayList arrayList = a54Var.r1;
        k34 k34Var = a54Var.S;
        if (a54Var.g0) {
            return false;
        }
        a44 a44Var = a54Var.T;
        if (a44Var != null) {
            a44Var.E(null, true);
        }
        b24 b24Var = a54Var.W;
        if (b24Var != null && (n44Var = b24Var.r) != null) {
            n44Var.P1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(a54Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = wz3.a;
            if (i < 8 && k34Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(k34Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<o34> emojipacks = a54Var.getEmojipacks();
            char[] cArr2 = wz3.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((o34) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = k34Var.s;
                char[] cArr3 = wz3.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = bm.M(-9.0f);
                if (num != null) {
                    a54Var.Q.G0();
                    a54Var.V(num.intValue());
                    a54Var.F(num.intValue(), i2);
                    a54Var.j(0, null);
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
            a54 a54Var = this.g0;
            View view = a54Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            a54Var.K.invalidate();
        }
    }
}
