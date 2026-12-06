// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class b34 extends f14 {
    public final /* synthetic */ w44 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b34(w44 w44Var, Context context, nvb nvbVar, boolean z, o14 o14Var, boolean z2) {
        super(context, nvbVar, true, false, true, z, 0, o14Var, svb.w0(svb.v6, nvbVar), z2);
        this.g0 = w44Var;
    }

    @Override // f14
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // f14
    public final void e() {
        w44 w44Var = this.g0;
        ArrayList arrayList = w44Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || qh7.s1(w44Var.d1).b4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        uic.h(uic.t0);
    }

    @Override // f14
    public final boolean g(k34 k34Var) {
        return k34Var.f || this.g0.q1.contains(Long.valueOf(k34Var.b.id));
    }

    @Override // f14
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // f14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        j44 j44Var;
        w44 w44Var = this.g0;
        ArrayList arrayList = w44Var.r1;
        g34 g34Var = w44Var.S;
        if (w44Var.g0) {
            return false;
        }
        w34 w34Var = w44Var.T;
        if (w34Var != null) {
            w34Var.E(null, true);
        }
        w14 w14Var = w44Var.W;
        if (w14Var != null && (j44Var = w14Var.r) != null) {
            j44Var.P1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(w44Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = sz3.a;
            if (i < 8 && g34Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(g34Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<k34> emojipacks = w44Var.getEmojipacks();
            char[] cArr2 = sz3.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((k34) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = g34Var.s;
                char[] cArr3 = sz3.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = ul.M(-9.0f);
                if (num != null) {
                    w44Var.Q.G0();
                    w44Var.V(num.intValue());
                    w44Var.E(num.intValue(), i2);
                    w44Var.j(0, null);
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
            w44 w44Var = this.g0;
            View view = w44Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            w44Var.K.invalidate();
        }
    }
}
