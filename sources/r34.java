// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r34 extends v14 {
    public final /* synthetic */ m54 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r34(m54 m54Var, Context context, rxb rxbVar, boolean z, e24 e24Var, boolean z2) {
        super(context, rxbVar, true, false, true, z, 0, e24Var, vxb.u0(vxb.p6, rxbVar), z2);
        this.g0 = m54Var;
    }

    @Override // v14
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // v14
    public final void e() {
        m54 m54Var = this.g0;
        ArrayList arrayList = m54Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || ij7.s1(m54Var.d1).b4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        wkc.h(wkc.t0);
    }

    @Override // v14
    public final boolean g(a44 a44Var) {
        return a44Var.f || this.g0.q1.contains(Long.valueOf(a44Var.b.id));
    }

    @Override // v14
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // v14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        z44 z44Var;
        m54 m54Var = this.g0;
        ArrayList arrayList = m54Var.r1;
        w34 w34Var = m54Var.S;
        if (m54Var.g0) {
            return false;
        }
        m44 m44Var = m54Var.T;
        if (m44Var != null) {
            m44Var.E(null, true);
        }
        m24 m24Var = m54Var.W;
        if (m24Var != null && (z44Var = m24Var.r) != null) {
            z44Var.P1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(m54Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = i04.a;
            if (i < 8 && w34Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(w34Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<a44> emojipacks = m54Var.getEmojipacks();
            char[] cArr2 = i04.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((a44) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = w34Var.s;
                char[] cArr3 = i04.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = bm.M(-9.0f);
                if (num != null) {
                    m54Var.Q.H0();
                    m54Var.V(num.intValue());
                    m54Var.E(num.intValue(), i2);
                    m54Var.j(0, null);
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
            m54 m54Var = this.g0;
            View view = m54Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            m54Var.K.invalidate();
        }
    }
}
