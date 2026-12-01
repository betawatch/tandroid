// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hm9 implements oq9, vk9 {
    public final /* synthetic */ in9 a;

    public /* synthetic */ hm9(in9 in9Var) {
        this.a = in9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(xk9 xk9Var, wn9 wn9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        in9 in9Var = this.a;
        gn9 gn9Var = in9Var.p3;
        Editable text2 = xk9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(wn9Var);
            spanEnd = text2.getSpanEnd(wn9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            in9Var.q3(false);
            gn9Var.v(new hn9(in9Var, xk9Var, i, spanEnd, wn9Var), xk9Var);
            return;
        }
        TL_iv.textButton textbutton = wn9Var.a;
        if (textbutton != null) {
            vl9 vl9Var = in9Var.R3;
            if (vl9Var != null) {
                vl9Var.d();
            }
            TL_keyboard.RichButtonStyle richButtonStyle = textbutton.style;
            if (richButtonStyle != null) {
                if (richButtonStyle.bg_primary) {
                    c = 2;
                } else if (richButtonStyle.bg_danger) {
                    c = 3;
                } else if (richButtonStyle.bg_success) {
                    c = 0;
                }
                if (richButtonStyle == null) {
                    richButtonStyle = new TL_keyboard.RichButtonStyle();
                }
                richButtonStyle.flags = 0;
                richButtonStyle.bg_primary = c != 1;
                richButtonStyle.bg_danger = c != 2;
                richButtonStyle.bg_success = c != 3;
                richButtonStyle.link = false;
                textbutton.style = richButtonStyle;
                text = xk9Var.getText();
                if (text != null || text.getSpanStart(wn9Var) < 0) {
                }
                ap9 ap9Var = wn9Var.b;
                if (ap9Var != null && wn9Var.c == xk9Var) {
                    ap9Var.h = null;
                    ap9Var.a.a.h(xk9Var);
                    wn9Var.c = null;
                }
                text.removeSpan(wn9Var);
                wn9 wn9Var2 = new wn9(textbutton);
                wn9Var2.a(in9Var.n3, in9Var.o3, xk9Var);
                text.setSpan(wn9Var2, i, spanEnd, 33);
                dv3 dv3Var = xk9Var.U1;
                if (dv3Var != null) {
                    dv3Var.p();
                }
                xk9Var.w2 = true;
                xk9Var.invalidate();
                xk9Var.requestLayout();
                xk9Var.f();
                gn9Var.onContentChanged();
                return;
            }
            c = 1;
            if (richButtonStyle == null) {
            }
            richButtonStyle.flags = 0;
            richButtonStyle.bg_primary = c != 1;
            richButtonStyle.bg_danger = c != 2;
            richButtonStyle.bg_success = c != 3;
            richButtonStyle.link = false;
            textbutton.style = richButtonStyle;
            text = xk9Var.getText();
            if (text != null) {
            }
        }
    }
}
