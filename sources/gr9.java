// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class gr9 {
    public final wl0 a;
    public final int b;
    public final /* synthetic */ jr9 c;

    public gr9(jr9 jr9Var, wl0 wl0Var, int i) {
        this.c = jr9Var;
        this.a = wl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        if (TextUtils.isEmpty(str) || !xr9.c(inlineButtonType) || (d = d()) == null) {
            return;
        }
        int i = this.b;
        boolean z = i >= 0 && i < d.buttons.size();
        if (z || d.buttons.size() < 8) {
            jr9 jr9Var = this.c;
            xp9 xp9Var = jr9Var.S3;
            if (xp9Var != null) {
                xp9Var.d();
            }
            TL_keyboard.PageButton pageButton = z ? d.buttons.get(i) : new TL_keyboard.PageButton();
            pageButton.text = hv9.f(str);
            pageButton.type = inlineButtonType;
            if (pageButton.style == null) {
                pageButton.style = new TL_keyboard.RichButtonStyle();
            }
            if (!z) {
                d.buttons.add(pageButton);
            }
            jr9Var.h3.O(false);
            xp9 xp9Var2 = jr9Var.S3;
            if (xp9Var2 != null) {
                xp9Var2.h();
            }
            jr9Var.q3.onContentChanged();
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d == null || (i = this.b) < 0 || i >= d.buttons.size()) {
            return;
        }
        jr9 jr9Var = this.c;
        xp9 xp9Var = jr9Var.S3;
        if (xp9Var != null) {
            xp9Var.d();
        }
        d.buttons.remove(i);
        jr9Var.h3.O(false);
        xp9 xp9Var2 = jr9Var.S3;
        if (xp9Var2 != null) {
            xp9Var2.h();
        }
        jr9Var.q3.onContentChanged();
    }

    public final boolean c() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        return d != null && (i = this.b) >= 0 && i < d.buttons.size();
    }

    public final TL_iv.pageBlockButtonRow d() {
        wl0 wl0Var = this.a;
        if (wl0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
            return (TL_iv.pageBlockButtonRow) pageBlock;
        }
        return null;
    }
}
