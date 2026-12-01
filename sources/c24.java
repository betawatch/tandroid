// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c24 extends g04 {
    public final /* synthetic */ x34 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c24(x34 x34Var, Context context, ysb ysbVar, boolean z, p04 p04Var, boolean z2) {
        super(context, ysbVar, true, false, true, z, 0, p04Var, ctb.v0(ctb.v6, ysbVar), z2);
        this.g0 = x34Var;
    }

    @Override // g04
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // g04
    public final void e() {
        x34 x34Var = this.g0;
        ArrayList arrayList = x34Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || fg7.s1(x34Var.d1).Z3.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        bgc.h(bgc.t0);
    }

    @Override // g04
    public final boolean g(l24 l24Var) {
        return l24Var.f || this.g0.q1.contains(Long.valueOf(l24Var.b.id));
    }

    @Override // g04
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // g04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        k34 k34Var;
        x34 x34Var = this.g0;
        ArrayList arrayList = x34Var.r1;
        h24 h24Var = x34Var.S;
        if (x34Var.g0) {
            return false;
        }
        x24 x24Var = x34Var.T;
        if (x24Var != null) {
            x24Var.E(null, true);
        }
        x04 x04Var = x34Var.W;
        if (x04Var != null && (k34Var = x04Var.r) != null) {
            k34Var.O1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(x34Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = ty3.a;
            if (i < 8 && h24Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(h24Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<l24> emojipacks = x34Var.getEmojipacks();
            char[] cArr2 = ty3.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((l24) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = h24Var.s;
                char[] cArr3 = ty3.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = gl.M(-9.0f);
                if (num != null) {
                    x34Var.Q.G0();
                    x34Var.V(num.intValue());
                    x34Var.F(num.intValue(), i2);
                    x34Var.j(0, null);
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
            x34 x34Var = this.g0;
            View view = x34Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            x34Var.K.invalidate();
        }
    }
}
