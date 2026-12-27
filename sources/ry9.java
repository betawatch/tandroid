// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ry9 {
    public final jn0 a;
    public final int b;
    public final /* synthetic */ uy9 c;

    public ry9(uy9 uy9Var, jn0 jn0Var, int i) {
        this.c = uy9Var;
        this.a = jn0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        if (TextUtils.isEmpty(str) || !iz9.c(inlineButtonType) || (d = d()) == null) {
            return;
        }
        int i = this.b;
        boolean z = i >= 0 && i < d.buttons.size();
        if (z || d.buttons.size() < 8) {
            uy9 uy9Var = this.c;
            jx9 jx9Var = uy9Var.U3;
            if (jx9Var != null) {
                jx9Var.d();
            }
            TL_keyboard.PageButton pageButton = z ? d.buttons.get(i) : new TL_keyboard.PageButton();
            pageButton.text = s2a.f(str);
            pageButton.type = inlineButtonType;
            if (pageButton.style == null) {
                pageButton.style = new TL_keyboard.RichButtonStyle();
            }
            if (!z) {
                d.buttons.add(pageButton);
            }
            uy9Var.j3.O(false);
            jx9 jx9Var2 = uy9Var.U3;
            if (jx9Var2 != null) {
                jx9Var2.h();
            }
            uy9Var.s3.onContentChanged();
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d == null || (i = this.b) < 0 || i >= d.buttons.size()) {
            return;
        }
        uy9 uy9Var = this.c;
        jx9 jx9Var = uy9Var.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        d.buttons.remove(i);
        uy9Var.j3.O(false);
        jx9 jx9Var2 = uy9Var.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        uy9Var.s3.onContentChanged();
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
