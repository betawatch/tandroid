// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a44 extends q24 {
    public final /* synthetic */ t54 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a44(t54 t54Var, Context context, wie wieVar, boolean z, a34 a34Var, boolean z2) {
        super(context, wieVar, true, false, true, z, 0, a34Var, aje.u0(aje.p6, wieVar), z2);
        this.j0 = t54Var;
    }

    @Override // q24
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override // q24
    public final void e() {
        t54 t54Var = this.j0;
        ArrayList arrayList = t54Var.r1;
        if (arrayList.size() <= 0 || ((rrc) arrayList.get(0)).set == null || gj7.w1(t54Var.g1).e4.getLong("emoji_featured_hidden", 0L) == ((rrc) arrayList.get(0)).set.id) {
            return;
        }
        b6f.h(b6f.w0);
    }

    @Override // q24
    public final boolean g(i44 i44Var) {
        return i44Var.f || this.j0.t1.contains(Long.valueOf(i44Var.b.id));
    }

    @Override // q24
    public final ColorFilter getEmojiColorFilter() {
        return this.j0.h2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // q24
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        h54 h54Var;
        t54 t54Var = this.j0;
        ArrayList arrayList = t54Var.u1;
        f44 f44Var = t54Var.V;
        if (t54Var.j0) {
            return false;
        }
        u44 u44Var = t54Var.W;
        if (u44Var != null) {
            u44Var.E(null, true);
        }
        h34 h34Var = t54Var.c0;
        if (h34Var != null && (h54Var = h34Var.r) != null) {
            h54Var.R1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(t54Var.h0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = f14.a;
            if (i < 8 && f44Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(f44Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<i44> emojipacks = t54Var.getEmojipacks();
            char[] cArr2 = f14.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((i44) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = f44Var.s;
                char[] cArr3 = f14.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = nm.M(-9.0f);
                if (num != null) {
                    t54Var.T.I0();
                    t54Var.U(num.intValue());
                    t54Var.D(num.intValue(), i2);
                    t54Var.j(0, null);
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
            t54 t54Var = this.j0;
            View view = t54Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            t54Var.N.invalidate();
        }
    }
}
