// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class lp9 {
    public final ql0 a;
    public final int b;
    public final /* synthetic */ op9 c;

    public lp9(op9 op9Var, ql0 ql0Var, int i) {
        this.c = op9Var;
        this.a = ql0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        if (TextUtils.isEmpty(str) || !cq9.c(inlineButtonType) || (d = d()) == null) {
            return;
        }
        int i = this.b;
        boolean z = i >= 0 && i < d.buttons.size();
        if (z || d.buttons.size() < 8) {
            op9 op9Var = this.c;
            co9 co9Var = op9Var.S3;
            if (co9Var != null) {
                co9Var.d();
            }
            TL_keyboard.PageButton pageButton = z ? d.buttons.get(i) : new TL_keyboard.PageButton();
            pageButton.text = mt9.f(str);
            pageButton.type = inlineButtonType;
            if (pageButton.style == null) {
                pageButton.style = new TL_keyboard.RichButtonStyle();
            }
            if (!z) {
                d.buttons.add(pageButton);
            }
            op9Var.h3.O(false);
            co9 co9Var2 = op9Var.S3;
            if (co9Var2 != null) {
                co9Var2.h();
            }
            op9Var.q3.onContentChanged();
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d == null || (i = this.b) < 0 || i >= d.buttons.size()) {
            return;
        }
        op9 op9Var = this.c;
        co9 co9Var = op9Var.S3;
        if (co9Var != null) {
            co9Var.d();
        }
        d.buttons.remove(i);
        op9Var.h3.O(false);
        co9 co9Var2 = op9Var.S3;
        if (co9Var2 != null) {
            co9Var2.h();
        }
        op9Var.q3.onContentChanged();
    }

    public final boolean c() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        return d != null && (i = this.b) >= 0 && i < d.buttons.size();
    }

    public final TL_iv.pageBlockButtonRow d() {
        ql0 ql0Var = this.a;
        if (ql0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = ql0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
            return (TL_iv.pageBlockButtonRow) pageBlock;
        }
        return null;
    }
}
