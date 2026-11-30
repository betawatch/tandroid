// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class uk9 {
    public final mk0 a;
    public final int b;
    public final /* synthetic */ xk9 c;

    public uk9(xk9 xk9Var, mk0 mk0Var, int i) {
        this.c = xk9Var;
        this.a = mk0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        if (TextUtils.isEmpty(str) || !ll9.c(inlineButtonType) || (d = d()) == null) {
            return;
        }
        int i = this.b;
        boolean z = i >= 0 && i < d.buttons.size();
        if (z || d.buttons.size() < 8) {
            xk9 xk9Var = this.c;
            kj9 kj9Var = xk9Var.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            TL_keyboard.PageButton pageButton = z ? d.buttons.get(i) : new TL_keyboard.PageButton();
            pageButton.text = uo9.f(str);
            pageButton.type = inlineButtonType;
            if (pageButton.style == null) {
                pageButton.style = new TL_keyboard.RichButtonStyle();
            }
            if (!z) {
                d.buttons.add(pageButton);
            }
            xk9Var.g3.O(false);
            kj9 kj9Var2 = xk9Var.R3;
            if (kj9Var2 != null) {
                kj9Var2.h();
            }
            xk9Var.p3.onContentChanged();
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d == null || (i = this.b) < 0 || i >= d.buttons.size()) {
            return;
        }
        xk9 xk9Var = this.c;
        kj9 kj9Var = xk9Var.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        d.buttons.remove(i);
        xk9Var.g3.O(false);
        kj9 kj9Var2 = xk9Var.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        xk9Var.p3.onContentChanged();
    }

    public final boolean c() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        return d != null && (i = this.b) >= 0 && i < d.buttons.size();
    }

    public final TL_iv.pageBlockButtonRow d() {
        mk0 mk0Var = this.a;
        if (mk0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
            return (TL_iv.pageBlockButtonRow) pageBlock;
        }
        return null;
    }
}
