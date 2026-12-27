// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class rz9 {
    public final jn0 a;
    public final int b;
    public final /* synthetic */ uz9 c;

    public rz9(uz9 uz9Var, jn0 jn0Var, int i) {
        this.c = uz9Var;
        this.a = jn0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        if (TextUtils.isEmpty(str) || !i0a.c(inlineButtonType) || (d = d()) == null) {
            return;
        }
        int i = this.b;
        boolean z = i >= 0 && i < d.buttons.size();
        if (z || d.buttons.size() < 8) {
            uz9 uz9Var = this.c;
            iy9 iy9Var = uz9Var.U3;
            if (iy9Var != null) {
                iy9Var.d();
            }
            TL_keyboard.PageButton pageButton = z ? d.buttons.get(i) : new TL_keyboard.PageButton();
            pageButton.text = r3a.f(str);
            pageButton.type = inlineButtonType;
            if (pageButton.style == null) {
                pageButton.style = new TL_keyboard.RichButtonStyle();
            }
            if (!z) {
                d.buttons.add(pageButton);
            }
            uz9Var.j3.O(false);
            iy9 iy9Var2 = uz9Var.U3;
            if (iy9Var2 != null) {
                iy9Var2.h();
            }
            uz9Var.s3.onContentChanged();
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d == null || (i = this.b) < 0 || i >= d.buttons.size()) {
            return;
        }
        uz9 uz9Var = this.c;
        iy9 iy9Var = uz9Var.U3;
        if (iy9Var != null) {
            iy9Var.d();
        }
        d.buttons.remove(i);
        uz9Var.j3.O(false);
        iy9 iy9Var2 = uz9Var.U3;
        if (iy9Var2 != null) {
            iy9Var2.h();
        }
        uz9Var.s3.onContentChanged();
    }

    public final boolean c() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        return d != null && (i = this.b) >= 0 && i < d.buttons.size();
    }

    public final TL_iv.pageBlockButtonRow d() {
        jn0 jn0Var = this.a;
        if (jn0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = jn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
            return (TL_iv.pageBlockButtonRow) pageBlock;
        }
        return null;
    }
}
