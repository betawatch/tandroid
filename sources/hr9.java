// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class hr9 {
    public final wl0 a;
    public final int b;
    public final /* synthetic */ kr9 c;

    public hr9(kr9 kr9Var, wl0 wl0Var, int i) {
        this.c = kr9Var;
        this.a = wl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        if (TextUtils.isEmpty(str) || !yr9.c(inlineButtonType) || (d = d()) == null) {
            return;
        }
        int i = this.b;
        boolean z = i >= 0 && i < d.buttons.size();
        if (z || d.buttons.size() < 8) {
            kr9 kr9Var = this.c;
            yp9 yp9Var = kr9Var.S3;
            if (yp9Var != null) {
                yp9Var.d();
            }
            TL_keyboard.PageButton pageButton = z ? d.buttons.get(i) : new TL_keyboard.PageButton();
            pageButton.text = iv9.f(str);
            pageButton.type = inlineButtonType;
            if (pageButton.style == null) {
                pageButton.style = new TL_keyboard.RichButtonStyle();
            }
            if (!z) {
                d.buttons.add(pageButton);
            }
            kr9Var.h3.O(false);
            yp9 yp9Var2 = kr9Var.S3;
            if (yp9Var2 != null) {
                yp9Var2.h();
            }
            kr9Var.q3.onContentChanged();
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d == null || (i = this.b) < 0 || i >= d.buttons.size()) {
            return;
        }
        kr9 kr9Var = this.c;
        yp9 yp9Var = kr9Var.S3;
        if (yp9Var != null) {
            yp9Var.d();
        }
        d.buttons.remove(i);
        kr9Var.h3.O(false);
        yp9 yp9Var2 = kr9Var.S3;
        if (yp9Var2 != null) {
            yp9Var2.h();
        }
        kr9Var.q3.onContentChanged();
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
