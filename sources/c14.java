// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c14 extends gz3 {
    public final /* synthetic */ x24 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c14(x24 x24Var, Context context, kqb kqbVar, boolean z, pz3 pz3Var, boolean z2) {
        super(context, kqbVar, true, false, true, z, 0, pz3Var, pqb.v0(pqb.v6, kqbVar), z2);
        this.g0 = x24Var;
    }

    @Override // gz3
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // gz3
    public final void e() {
        x24 x24Var = this.g0;
        ArrayList arrayList = x24Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || ce7.s1(x24Var.d1).Z3.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        pdc.h(pdc.t0);
    }

    @Override // gz3
    public final boolean g(l14 l14Var) {
        return l14Var.f || this.g0.q1.contains(Long.valueOf(l14Var.b.id));
    }

    @Override // gz3
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // gz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        k24 k24Var;
        x24 x24Var = this.g0;
        ArrayList arrayList = x24Var.r1;
        h14 h14Var = x24Var.S;
        if (x24Var.g0) {
            return false;
        }
        x14 x14Var = x24Var.T;
        if (x14Var != null) {
            x14Var.E(null, true);
        }
        xz3 xz3Var = x24Var.W;
        if (xz3Var != null && (k24Var = xz3Var.r) != null) {
            k24Var.L1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(x24Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = sx3.a;
            if (i < 8 && h14Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(h14Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<l14> emojipacks = x24Var.getEmojipacks();
            char[] cArr2 = sx3.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((l14) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = h14Var.s;
                char[] cArr3 = sx3.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = gl.M(-9.0f);
                if (num != null) {
                    x24Var.Q.F0();
                    x24Var.U(num.intValue());
                    x24Var.E(num.intValue(), i2);
                    x24Var.j(0, null);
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
            x24 x24Var = this.g0;
            View view = x24Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            x24Var.K.invalidate();
        }
    }
}
