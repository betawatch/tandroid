// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gm9 implements nq9, uk9 {
    public final /* synthetic */ hn9 a;

    public /* synthetic */ gm9(hn9 hn9Var) {
        this.a = hn9Var;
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
    public final void a(wk9 wk9Var, vn9 vn9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        hn9 hn9Var = this.a;
        fn9 fn9Var = hn9Var.p3;
        Editable text2 = wk9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(vn9Var);
            spanEnd = text2.getSpanEnd(vn9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            hn9Var.q3(false);
            fn9Var.v(new gn9(hn9Var, wk9Var, i, spanEnd, vn9Var), wk9Var);
            return;
        }
        TL_iv.textButton textbutton = vn9Var.a;
        if (textbutton != null) {
            ul9 ul9Var = hn9Var.R3;
            if (ul9Var != null) {
                ul9Var.d();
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
                text = wk9Var.getText();
                if (text != null || text.getSpanStart(vn9Var) < 0) {
                }
                yo9 yo9Var = vn9Var.b;
                if (yo9Var != null && vn9Var.c == wk9Var) {
                    yo9Var.h = null;
                    yo9Var.a.a.h(wk9Var);
                    vn9Var.c = null;
                }
                text.removeSpan(vn9Var);
                vn9 vn9Var2 = new vn9(textbutton);
                vn9Var2.a(hn9Var.n3, hn9Var.o3, wk9Var);
                text.setSpan(vn9Var2, i, spanEnd, 33);
                ev3 ev3Var = wk9Var.U1;
                if (ev3Var != null) {
                    ev3Var.e();
                }
                wk9Var.w2 = true;
                wk9Var.invalidate();
                wk9Var.requestLayout();
                wk9Var.f();
                fn9Var.onContentChanged();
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
            text = wk9Var.getText();
            if (text != null) {
            }
        }
    }
}
