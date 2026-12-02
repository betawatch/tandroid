// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class fn9 {
    public final xk0 a;
    public final int b;
    public final /* synthetic */ in9 c;

    public fn9(in9 in9Var, xk0 xk0Var, int i) {
        this.c = in9Var;
        this.a = xk0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        if (TextUtils.isEmpty(str) || !wn9.c(inlineButtonType) || (d = d()) == null) {
            return;
        }
        int i = this.b;
        boolean z = i >= 0 && i < d.buttons.size();
        if (z || d.buttons.size() < 8) {
            in9 in9Var = this.c;
            vl9 vl9Var = in9Var.R3;
            if (vl9Var != null) {
                vl9Var.d();
            }
            TL_keyboard.PageButton pageButton = z ? d.buttons.get(i) : new TL_keyboard.PageButton();
            pageButton.text = gr9.f(str);
            pageButton.type = inlineButtonType;
            if (pageButton.style == null) {
                pageButton.style = new TL_keyboard.RichButtonStyle();
            }
            if (!z) {
                d.buttons.add(pageButton);
            }
            in9Var.g3.O(false);
            vl9 vl9Var2 = in9Var.R3;
            if (vl9Var2 != null) {
                vl9Var2.h();
            }
            in9Var.p3.onContentChanged();
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d == null || (i = this.b) < 0 || i >= d.buttons.size()) {
            return;
        }
        in9 in9Var = this.c;
        vl9 vl9Var = in9Var.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        d.buttons.remove(i);
        in9Var.g3.O(false);
        vl9 vl9Var2 = in9Var.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        in9Var.p3.onContentChanged();
    }

    public final boolean c() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        return d != null && (i = this.b) >= 0 && i < d.buttons.size();
    }

    public final TL_iv.pageBlockButtonRow d() {
        xk0 xk0Var = this.a;
        if (xk0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
            return (TL_iv.pageBlockButtonRow) pageBlock;
        }
        return null;
    }
}
