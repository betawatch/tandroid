// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o74 extends t54 {
    public final /* synthetic */ i94 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o74(i94 i94Var, Context context, bqd bqdVar, boolean z, c64 c64Var, boolean z2) {
        super(context, bqdVar, true, false, true, z, 0, c64Var, fqd.u0(fqd.p6, bqdVar), z2);
        this.j0 = i94Var;
    }

    @Override // t54
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override // t54
    public final void e() {
        i94 i94Var = this.j0;
        ArrayList arrayList = i94Var.r1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || wp7.w1(i94Var.g1).e4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        aee.h(aee.w0);
    }

    @Override // t54
    public final boolean g(w74 w74Var) {
        return w74Var.f || this.j0.t1.contains(Long.valueOf(w74Var.b.id));
    }

    @Override // t54
    public final ColorFilter getEmojiColorFilter() {
        return this.j0.h2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // t54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        v84 v84Var;
        i94 i94Var = this.j0;
        ArrayList arrayList = i94Var.u1;
        t74 t74Var = i94Var.V;
        if (i94Var.j0) {
            return false;
        }
        i84 i84Var = i94Var.W;
        if (i84Var != null) {
            i84Var.E(null, true);
        }
        k64 k64Var = i94Var.c0;
        if (k64Var != null && (v84Var = k64Var.r) != null) {
            v84Var.R1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(i94Var.h0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = h44.a;
            if (i < 8 && t74Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(t74Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<w74> emojipacks = i94Var.getEmojipacks();
            char[] cArr2 = h44.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((w74) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = t74Var.s;
                char[] cArr3 = h44.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = an.M(-9.0f);
                if (num != null) {
                    i94Var.T.I0();
                    i94Var.U(num.intValue());
                    i94Var.D(num.intValue(), i2);
                    i94Var.j(0, null);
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
            i94 i94Var = this.j0;
            View view = i94Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            i94Var.N.invalidate();
        }
    }
}
