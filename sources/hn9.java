// default package

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class hn9 {
    public final xk9 a;
    public final int b;
    public final int c;
    public final wn9 d;
    public final TL_iv.RichText e;
    public final /* synthetic */ in9 f;

    public hn9(in9 in9Var, xk9 xk9Var, int i, int i2, wn9 wn9Var) {
        TL_iv.textButton textbutton;
        this.f = in9Var;
        this.a = xk9Var;
        this.b = i;
        this.c = i2;
        this.d = wn9Var;
        if (wn9Var == null || (textbutton = wn9Var.a) == null) {
            this.e = gr9.f(new SpannableStringBuilder(xk9Var.getText().subSequence(i, i2)));
        } else {
            this.e = textbutton.text;
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        xk9 xk9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (!wn9.c(inlineButtonType) || (text = (xk9Var = this.a).getText()) == null || (i = this.b) < 0) {
            return;
        }
        int length = text.length();
        int i2 = this.c;
        if (i2 > length || i >= i2) {
            return;
        }
        in9 in9Var = this.f;
        vl9 vl9Var = in9Var.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        wm9 wm9Var = in9Var.v3;
        if (wm9Var != null) {
            wm9Var.e(false);
        }
        xk9Var.setLocked(false);
        for (wn9 wn9Var : (wn9[]) text.getSpans(i, i2, wn9.class)) {
            text.removeSpan(wn9Var);
        }
        gr9.n(text, i, i2);
        gr9.m(text, i, i2);
        wn9 wn9Var2 = this.d;
        if (wn9Var2 == null || (textbutton = wn9Var2.a) == null) {
            textbutton = new TL_iv.textButton();
        }
        textbutton.text = this.e;
        textbutton.type = inlineButtonType;
        if (textbutton.style == null) {
            textbutton.style = new TL_keyboard.RichButtonStyle();
        }
        wn9 wn9Var3 = new wn9(textbutton);
        wn9Var3.a(in9Var.n3, in9Var.o3, xk9Var);
        text.setSpan(wn9Var3, i, i2, 33);
        wn9Var3.d(text);
        xk9Var.setSelection(Math.min(i2, xk9Var.length()));
        in9Var.Q3 = true;
        try {
            dv3 dv3Var = xk9Var.U1;
            if (dv3Var != null) {
                dv3Var.p();
            }
            xk9Var.w2 = true;
            xk9Var.invalidate();
            xk9Var.requestLayout();
            xk9Var.f();
            in9Var.Q3 = false;
            vl9 vl9Var2 = in9Var.R3;
            if (vl9Var2 != null) {
                vl9Var2.h();
            }
            in9Var.p3.onContentChanged();
        } catch (Throwable th) {
            in9Var.Q3 = false;
            throw th;
        }
    }
}
