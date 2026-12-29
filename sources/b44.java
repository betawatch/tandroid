// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b44 extends r24 {
    public final /* synthetic */ u54 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b44(u54 u54Var, Context context, ule uleVar, boolean z, b34 b34Var, boolean z2) {
        super(context, uleVar, true, false, true, z, 0, b34Var, yle.u0(yle.p6, uleVar), z2);
        this.j0 = u54Var;
    }

    @Override // r24
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override // r24
    public final void e() {
        u54 u54Var = this.j0;
        ArrayList arrayList = u54Var.r1;
        if (arrayList.size() <= 0 || ((juc) arrayList.get(0)).set == null || mk7.w1(u54Var.g1).e4.getLong("emoji_featured_hidden", 0L) == ((juc) arrayList.get(0)).set.id) {
            return;
        }
        t9f.h(t9f.w0);
    }

    @Override // r24
    public final boolean g(j44 j44Var) {
        return j44Var.f || this.j0.t1.contains(Long.valueOf(j44Var.b.id));
    }

    @Override // r24
    public final ColorFilter getEmojiColorFilter() {
        return this.j0.h2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // r24
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        i54 i54Var;
        u54 u54Var = this.j0;
        ArrayList arrayList = u54Var.u1;
        g44 g44Var = u54Var.V;
        if (u54Var.j0) {
            return false;
        }
        v44 v44Var = u54Var.W;
        if (v44Var != null) {
            v44Var.E(null, true);
        }
        i34 i34Var = u54Var.c0;
        if (i34Var != null && (i54Var = i34Var.r) != null) {
            i54Var.R1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(u54Var.h0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = g14.a;
            if (i < 8 && g44Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(g44Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<j44> emojipacks = u54Var.getEmojipacks();
            char[] cArr2 = g14.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((j44) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = g44Var.s;
                char[] cArr3 = g14.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = nm.M(-9.0f);
                if (num != null) {
                    u54Var.T.I0();
                    u54Var.U(num.intValue());
                    u54Var.D(num.intValue(), i2);
                    u54Var.j(0, null);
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
            u54 u54Var = this.j0;
            View view = u54Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            u54Var.N.invalidate();
        }
    }
}
