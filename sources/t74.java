// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class t74 extends y54 {
    public final /* synthetic */ n94 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t74(n94 n94Var, Context context, z6c z6cVar, boolean z, h64 h64Var, boolean z2) {
        super(context, z6cVar, true, false, true, z, 0, h64Var, d7c.u0(d7c.p6, z6cVar), z2);
        this.j0 = n94Var;
    }

    @Override // y54
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override // y54
    public final void e() {
        n94 n94Var = this.j0;
        ArrayList arrayList = n94Var.r1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || cq7.w1(n94Var.g1).e4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        yuc.h(yuc.w0);
    }

    @Override // y54
    public final boolean g(b84 b84Var) {
        return b84Var.f || this.j0.t1.contains(Long.valueOf(b84Var.b.id));
    }

    @Override // y54
    public final ColorFilter getEmojiColorFilter() {
        return this.j0.h2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // y54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        a94 a94Var;
        n94 n94Var = this.j0;
        ArrayList arrayList = n94Var.u1;
        y74 y74Var = n94Var.V;
        if (n94Var.j0) {
            return false;
        }
        n84 n84Var = n94Var.W;
        if (n84Var != null) {
            n84Var.E(null, true);
        }
        p64 p64Var = n94Var.c0;
        if (p64Var != null && (a94Var = p64Var.r) != null) {
            a94Var.R1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(n94Var.h0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = l44.a;
            if (i < 8 && y74Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(y74Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<b84> emojipacks = n94Var.getEmojipacks();
            char[] cArr2 = l44.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((b84) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = y74Var.s;
                char[] cArr3 = l44.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = cn.M(-9.0f);
                if (num != null) {
                    n94Var.T.I0();
                    n94Var.U(num.intValue());
                    n94Var.E(num.intValue(), i2);
                    n94Var.j(0, null);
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
            n94 n94Var = this.j0;
            View view = n94Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            n94Var.N.invalidate();
        }
    }
}
