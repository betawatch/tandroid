// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class lm9 {
    public final hm0 a;
    public final int b;
    public final /* synthetic */ om9 c;

    public lm9(om9 om9Var, hm0 hm0Var, int i) {
        this.c = om9Var;
        this.a = hm0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        hkc d;
        if (TextUtils.isEmpty(str) || !cn9.c(inlineButtonType) || (d = d()) == null) {
            return;
        }
        int i = this.b;
        boolean z = i >= 0 && i < d.buttons.size();
        if (z || d.buttons.size() < 8) {
            om9 om9Var = this.c;
            dl9 dl9Var = om9Var.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            TL_keyboard.PageButton pageButton = z ? d.buttons.get(i) : new TL_keyboard.PageButton();
            pageButton.text = eq9.f(str);
            pageButton.type = inlineButtonType;
            if (pageButton.style == null) {
                pageButton.style = new src();
            }
            if (!z) {
                d.buttons.add(pageButton);
            }
            om9Var.j3.O(false);
            dl9 dl9Var2 = om9Var.U3;
            if (dl9Var2 != null) {
                dl9Var2.h();
            }
            om9Var.s3.onContentChanged();
        }
    }

    public final void b() {
        int i;
        hkc d = d();
        if (d == null || (i = this.b) < 0 || i >= d.buttons.size()) {
            return;
        }
        om9 om9Var = this.c;
        dl9 dl9Var = om9Var.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        d.buttons.remove(i);
        om9Var.j3.O(false);
        dl9 dl9Var2 = om9Var.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        om9Var.s3.onContentChanged();
    }

    public final boolean c() {
        int i;
        hkc d = d();
        return d != null && (i = this.b) >= 0 && i < d.buttons.size();
    }

    public final hkc d() {
        hm0 hm0Var = this.a;
        if (hm0Var == null) {
            return null;
        }
        wjc wjcVar = hm0Var.b;
        if (wjcVar instanceof hkc) {
            return (hkc) wjcVar;
        }
        return null;
    }
}
