// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class jq9 {
    public final nm0 a;
    public final int b;
    public final /* synthetic */ mq9 c;

    public jq9(mq9 mq9Var, nm0 nm0Var, int i) {
        this.c = mq9Var;
        this.a = nm0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        if (TextUtils.isEmpty(str) || !ar9.c(inlineButtonType) || (d = d()) == null) {
            return;
        }
        int i = this.b;
        boolean z = i >= 0 && i < d.buttons.size();
        if (z || d.buttons.size() < 8) {
            mq9 mq9Var = this.c;
            bp9 bp9Var = mq9Var.U3;
            if (bp9Var != null) {
                bp9Var.d();
            }
            TL_keyboard.PageButton pageButton = z ? d.buttons.get(i) : new TL_keyboard.PageButton();
            pageButton.text = ju9.f(str);
            pageButton.type = inlineButtonType;
            if (pageButton.style == null) {
                pageButton.style = new xlc();
            }
            if (!z) {
                d.buttons.add(pageButton);
            }
            mq9Var.j3.O(false);
            bp9 bp9Var2 = mq9Var.U3;
            if (bp9Var2 != null) {
                bp9Var2.h();
            }
            mq9Var.s3.onContentChanged();
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d == null || (i = this.b) < 0 || i >= d.buttons.size()) {
            return;
        }
        mq9 mq9Var = this.c;
        bp9 bp9Var = mq9Var.U3;
        if (bp9Var != null) {
            bp9Var.d();
        }
        d.buttons.remove(i);
        mq9Var.j3.O(false);
        bp9 bp9Var2 = mq9Var.U3;
        if (bp9Var2 != null) {
            bp9Var2.h();
        }
        mq9Var.s3.onContentChanged();
    }

    public final boolean c() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        return d != null && (i = this.b) >= 0 && i < d.buttons.size();
    }

    public final TL_iv.pageBlockButtonRow d() {
        nm0 nm0Var = this.a;
        if (nm0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = nm0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
            return (TL_iv.pageBlockButtonRow) pageBlock;
        }
        return null;
    }
}
