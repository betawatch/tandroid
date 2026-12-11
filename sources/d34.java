// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d34 extends i14 {
    public final /* synthetic */ y44 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d34(y44 y44Var, Context context, ewb ewbVar, boolean z, r14 r14Var, boolean z2) {
        super(context, ewbVar, true, false, true, z, 0, r14Var, jwb.w0(jwb.v6, ewbVar), z2);
        this.g0 = y44Var;
    }

    @Override // i14
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // i14
    public final void e() {
        y44 y44Var = this.g0;
        ArrayList arrayList = y44Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || li7.s1(y44Var.d1).b4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        djc.h(djc.t0);
    }

    @Override // i14
    public final boolean g(m34 m34Var) {
        return m34Var.f || this.g0.q1.contains(Long.valueOf(m34Var.b.id));
    }

    @Override // i14
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // i14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        l44 l44Var;
        y44 y44Var = this.g0;
        ArrayList arrayList = y44Var.r1;
        i34 i34Var = y44Var.S;
        if (y44Var.g0) {
            return false;
        }
        y34 y34Var = y44Var.T;
        if (y34Var != null) {
            y34Var.E(null, true);
        }
        z14 z14Var = y44Var.W;
        if (z14Var != null && (l44Var = z14Var.r) != null) {
            l44Var.P1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(y44Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = uz3.a;
            if (i < 8 && i34Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(i34Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<m34> emojipacks = y44Var.getEmojipacks();
            char[] cArr2 = uz3.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((m34) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = i34Var.s;
                char[] cArr3 = uz3.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = am.M(-9.0f);
                if (num != null) {
                    y44Var.Q.G0();
                    y44Var.V(num.intValue());
                    y44Var.E(num.intValue(), i2);
                    y44Var.j(0, null);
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
            y44 y44Var = this.g0;
            View view = y44Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            y44Var.K.invalidate();
        }
    }
}
