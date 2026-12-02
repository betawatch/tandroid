// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class b24 extends f04 {
    public final /* synthetic */ w34 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b24(w34 w34Var, Context context, atb atbVar, boolean z, o04 o04Var, boolean z2) {
        super(context, atbVar, true, false, true, z, 0, o04Var, etb.v0(etb.v6, atbVar), z2);
        this.g0 = w34Var;
    }

    @Override // f04
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // f04
    public final void e() {
        w34 w34Var = this.g0;
        ArrayList arrayList = w34Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || fg7.s1(w34Var.d1).Z3.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        dgc.h(dgc.t0);
    }

    @Override // f04
    public final boolean g(k24 k24Var) {
        return k24Var.f || this.g0.q1.contains(Long.valueOf(k24Var.b.id));
    }

    @Override // f04
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // f04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        j34 j34Var;
        w34 w34Var = this.g0;
        ArrayList arrayList = w34Var.r1;
        g24 g24Var = w34Var.S;
        if (w34Var.g0) {
            return false;
        }
        w24 w24Var = w34Var.T;
        if (w24Var != null) {
            w24Var.E(null, true);
        }
        w04 w04Var = w34Var.W;
        if (w04Var != null && (j34Var = w04Var.r) != null) {
            j34Var.O1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(w34Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = sy3.a;
            if (i < 8 && g24Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(g24Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<k24> emojipacks = w34Var.getEmojipacks();
            char[] cArr2 = sy3.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((k24) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = g24Var.s;
                char[] cArr3 = sy3.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = gl.M(-9.0f);
                if (num != null) {
                    w34Var.Q.G0();
                    w34Var.V(num.intValue());
                    w34Var.F(num.intValue(), i2);
                    w34Var.j(0, null);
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
            w34 w34Var = this.g0;
            View view = w34Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            w34Var.K.invalidate();
        }
    }
}
