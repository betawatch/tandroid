// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o64 extends t44 {
    public final /* synthetic */ i84 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o64(i84 i84Var, Context context, f6c f6cVar, boolean z, c54 c54Var, boolean z2) {
        super(context, f6cVar, true, false, true, z, 0, c54Var, j6c.u0(j6c.p6, f6cVar), z2);
        this.j0 = i84Var;
    }

    @Override // t44
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override // t44
    public final void e() {
        i84 i84Var = this.j0;
        ArrayList arrayList = i84Var.r1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || ep7.s1(i84Var.g1).e4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        ztc.h(ztc.w0);
    }

    @Override // t44
    public final boolean g(w64 w64Var) {
        return w64Var.f || this.j0.t1.contains(Long.valueOf(w64Var.b.id));
    }

    @Override // t44
    public final ColorFilter getEmojiColorFilter() {
        return this.j0.h2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // t44
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        v74 v74Var;
        i84 i84Var = this.j0;
        ArrayList arrayList = i84Var.u1;
        t64 t64Var = i84Var.V;
        if (i84Var.j0) {
            return false;
        }
        i74 i74Var = i84Var.W;
        if (i74Var != null) {
            i74Var.E(null, true);
        }
        k54 k54Var = i84Var.c0;
        if (k54Var != null && (v74Var = k54Var.r) != null) {
            v74Var.P1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(i84Var.h0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = f34.a;
            if (i < 8 && t64Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(t64Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<w64> emojipacks = i84Var.getEmojipacks();
            char[] cArr2 = f34.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((w64) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = t64Var.s;
                char[] cArr3 = f34.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = cm.M(-9.0f);
                if (num != null) {
                    i84Var.T.I0();
                    i84Var.U(num.intValue());
                    i84Var.D(num.intValue(), i2);
                    i84Var.j(0, null);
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
            i84 i84Var = this.j0;
            View view = i84Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            i84Var.N.invalidate();
        }
    }
}
