// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gq9 {
    public final vl0 a;
    public final int b;
    public final /* synthetic */ jq9 c;

    public gq9(jq9 jq9Var, vl0 vl0Var, int i) {
        this.c = jq9Var;
        this.a = vl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        if (TextUtils.isEmpty(str) || !xq9.c(inlineButtonType) || (d = d()) == null) {
            return;
        }
        int i = this.b;
        boolean z = i >= 0 && i < d.buttons.size();
        if (z || d.buttons.size() < 8) {
            jq9 jq9Var = this.c;
            wo9 wo9Var = jq9Var.S3;
            if (wo9Var != null) {
                wo9Var.d();
            }
            TL_keyboard.PageButton pageButton = z ? d.buttons.get(i) : new TL_keyboard.PageButton();
            pageButton.text = hu9.f(str);
            pageButton.type = inlineButtonType;
            if (pageButton.style == null) {
                pageButton.style = new TL_keyboard.RichButtonStyle();
            }
            if (!z) {
                d.buttons.add(pageButton);
            }
            jq9Var.h3.O(false);
            wo9 wo9Var2 = jq9Var.S3;
            if (wo9Var2 != null) {
                wo9Var2.h();
            }
            jq9Var.q3.onContentChanged();
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d == null || (i = this.b) < 0 || i >= d.buttons.size()) {
            return;
        }
        jq9 jq9Var = this.c;
        wo9 wo9Var = jq9Var.S3;
        if (wo9Var != null) {
            wo9Var.d();
        }
        d.buttons.remove(i);
        jq9Var.h3.O(false);
        wo9 wo9Var2 = jq9Var.S3;
        if (wo9Var2 != null) {
            wo9Var2.h();
        }
        jq9Var.q3.onContentChanged();
    }

    public final boolean c() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        return d != null && (i = this.b) >= 0 && i < d.buttons.size();
    }

    public final TL_iv.pageBlockButtonRow d() {
        vl0 vl0Var = this.a;
        if (vl0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
            return (TL_iv.pageBlockButtonRow) pageBlock;
        }
        return null;
    }
}
