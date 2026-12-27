// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p74 extends u54 {
    public final /* synthetic */ j94 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p74(j94 j94Var, Context context, krd krdVar, boolean z, d64 d64Var, boolean z2) {
        super(context, krdVar, true, false, true, z, 0, d64Var, ord.u0(ord.p6, krdVar), z2);
        this.j0 = j94Var;
    }

    @Override // u54
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override // u54
    public final void e() {
        j94 j94Var = this.j0;
        ArrayList arrayList = j94Var.r1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || kq7.w1(j94Var.g1).e4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        mfe.h(mfe.w0);
    }

    @Override // u54
    public final boolean g(x74 x74Var) {
        return x74Var.f || this.j0.t1.contains(Long.valueOf(x74Var.b.id));
    }

    @Override // u54
    public final ColorFilter getEmojiColorFilter() {
        return this.j0.h2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // u54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        w84 w84Var;
        j94 j94Var = this.j0;
        ArrayList arrayList = j94Var.u1;
        u74 u74Var = j94Var.V;
        if (j94Var.j0) {
            return false;
        }
        j84 j84Var = j94Var.W;
        if (j84Var != null) {
            j84Var.E(null, true);
        }
        l64 l64Var = j94Var.c0;
        if (l64Var != null && (w84Var = l64Var.r) != null) {
            w84Var.R1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(j94Var.h0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = i44.a;
            if (i < 8 && u74Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(u74Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<x74> emojipacks = j94Var.getEmojipacks();
            char[] cArr2 = i44.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((x74) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = u74Var.s;
                char[] cArr3 = i44.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = an.M(-9.0f);
                if (num != null) {
                    j94Var.T.I0();
                    j94Var.U(num.intValue());
                    j94Var.D(num.intValue(), i2);
                    j94Var.j(0, null);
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
            j94 j94Var = this.j0;
            View view = j94Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            j94Var.N.invalidate();
        }
    }
}
