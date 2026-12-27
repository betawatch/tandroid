// default package

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ty9 {
    public final jw9 a;
    public final int b;
    public final int c;
    public final iz9 d;
    public final TL_iv.RichText e;
    public final /* synthetic */ uy9 f;

    public ty9(uy9 uy9Var, jw9 jw9Var, int i, int i2, iz9 iz9Var) {
        TL_iv.textButton textbutton;
        this.f = uy9Var;
        this.a = jw9Var;
        this.b = i;
        this.c = i2;
        this.d = iz9Var;
        if (iz9Var == null || (textbutton = iz9Var.a) == null) {
            this.e = s2a.f(new SpannableStringBuilder(jw9Var.getText().subSequence(i, i2)));
        } else {
            this.e = textbutton.text;
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        jw9 jw9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (!iz9.c(inlineButtonType) || (text = (jw9Var = this.a).getText()) == null || (i = this.b) < 0) {
            return;
        }
        int length = text.length();
        int i2 = this.c;
        if (i2 > length || i >= i2) {
            return;
        }
        uy9 uy9Var = this.f;
        jx9 jx9Var = uy9Var.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        iy9 iy9Var = uy9Var.y3;
        if (iy9Var != null) {
            iy9Var.e(false);
        }
        jw9Var.setLocked(false);
        for (iz9 iz9Var : (iz9[]) text.getSpans(i, i2, iz9.class)) {
            text.removeSpan(iz9Var);
        }
        s2a.n(text, i, i2);
        s2a.m(text, i, i2);
        iz9 iz9Var2 = this.d;
        if (iz9Var2 == null || (textbutton = iz9Var2.a) == null) {
            textbutton = new TL_iv.textButton();
        }
        textbutton.text = this.e;
        textbutton.type = inlineButtonType;
        if (textbutton.style == null) {
            textbutton.style = new TL_keyboard.RichButtonStyle();
        }
        iz9 iz9Var3 = new iz9(textbutton);
        iz9Var3.a(uy9Var.q3, uy9Var.r3, jw9Var);
        text.setSpan(iz9Var3, i, i2, 33);
        iz9Var3.d(text);
        jw9Var.setSelection(Math.min(i2, jw9Var.length()));
        uy9Var.T3 = true;
        try {
            l04 l04Var = jw9Var.X1;
            if (l04Var != null) {
                l04Var.h();
            }
            jw9Var.z2 = true;
            jw9Var.invalidate();
            jw9Var.requestLayout();
            jw9Var.f();
            uy9Var.T3 = false;
            jx9 jx9Var2 = uy9Var.U3;
            if (jx9Var2 != null) {
                jx9Var2.h();
            }
            uy9Var.s3.onContentChanged();
        } catch (Throwable th) {
            uy9Var.T3 = false;
            throw th;
        }
    }
}
