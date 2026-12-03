// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class un9 {
    public final jl0 a;
    public final int b;
    public final /* synthetic */ xn9 c;

    public un9(xn9 xn9Var, jl0 jl0Var, int i) {
        this.c = xn9Var;
        this.a = jl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        if (TextUtils.isEmpty(str) || !lo9.c(inlineButtonType) || (d = d()) == null) {
            return;
        }
        int i = this.b;
        boolean z = i >= 0 && i < d.buttons.size();
        if (z || d.buttons.size() < 8) {
            xn9 xn9Var = this.c;
            km9 km9Var = xn9Var.R3;
            if (km9Var != null) {
                km9Var.d();
            }
            TL_keyboard.PageButton pageButton = z ? d.buttons.get(i) : new TL_keyboard.PageButton();
            pageButton.text = vr9.f(str);
            pageButton.type = inlineButtonType;
            if (pageButton.style == null) {
                pageButton.style = new TL_keyboard.RichButtonStyle();
            }
            if (!z) {
                d.buttons.add(pageButton);
            }
            xn9Var.g3.O(false);
            km9 km9Var2 = xn9Var.R3;
            if (km9Var2 != null) {
                km9Var2.h();
            }
            xn9Var.p3.onContentChanged();
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d == null || (i = this.b) < 0 || i >= d.buttons.size()) {
            return;
        }
        xn9 xn9Var = this.c;
        km9 km9Var = xn9Var.R3;
        if (km9Var != null) {
            km9Var.d();
        }
        d.buttons.remove(i);
        xn9Var.g3.O(false);
        km9 km9Var2 = xn9Var.R3;
        if (km9Var2 != null) {
            km9Var2.h();
        }
        xn9Var.p3.onContentChanged();
    }

    public final boolean c() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        return d != null && (i = this.b) >= 0 && i < d.buttons.size();
    }

    public final TL_iv.pageBlockButtonRow d() {
        jl0 jl0Var = this.a;
        if (jl0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = jl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
            return (TL_iv.pageBlockButtonRow) pageBlock;
        }
        return null;
    }
}
