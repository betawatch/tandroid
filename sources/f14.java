// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f14 extends jz3 {
    public final /* synthetic */ a34 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f14(a34 a34Var, Context context, trb trbVar, boolean z, sz3 sz3Var, boolean z2) {
        super(context, trbVar, true, false, true, z, 0, sz3Var, xrb.v0(xrb.v6, trbVar), z2);
        this.g0 = a34Var;
    }

    @Override // jz3
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // jz3
    public final void e() {
        a34 a34Var = this.g0;
        ArrayList arrayList = a34Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || ef7.s1(a34Var.d1).Z3.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        wec.h(wec.t0);
    }

    @Override // jz3
    public final boolean g(o14 o14Var) {
        return o14Var.f || this.g0.q1.contains(Long.valueOf(o14Var.b.id));
    }

    @Override // jz3
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // jz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        n24 n24Var;
        a34 a34Var = this.g0;
        ArrayList arrayList = a34Var.r1;
        k14 k14Var = a34Var.S;
        if (a34Var.g0) {
            return false;
        }
        a24 a24Var = a34Var.T;
        if (a24Var != null) {
            a24Var.E(null, true);
        }
        a04 a04Var = a34Var.W;
        if (a04Var != null && (n24Var = a04Var.r) != null) {
            n24Var.L1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(a34Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = vx3.a;
            if (i < 8 && k14Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(k14Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<o14> emojipacks = a34Var.getEmojipacks();
            char[] cArr2 = vx3.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((o14) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = k14Var.s;
                char[] cArr3 = vx3.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = hl.M(-9.0f);
                if (num != null) {
                    a34Var.Q.F0();
                    a34Var.U(num.intValue());
                    a34Var.E(num.intValue(), i2);
                    a34Var.j(0, null);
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
            a34 a34Var = this.g0;
            View view = a34Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            a34Var.K.invalidate();
        }
    }
}
