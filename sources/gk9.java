// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gk9 implements mo9, ti9 {
    public final /* synthetic */ hl9 a;

    public /* synthetic */ gk9(hl9 hl9Var) {
        this.a = hl9Var;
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
    public final void a(vi9 vi9Var, vl9 vl9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        hl9 hl9Var = this.a;
        fl9 fl9Var = hl9Var.p3;
        Editable text2 = vi9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(vl9Var);
            spanEnd = text2.getSpanEnd(vl9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            hl9Var.m3(false);
            fl9Var.H(new gl9(hl9Var, vi9Var, i, spanEnd, vl9Var), vi9Var);
            return;
        }
        TL_iv.textButton textbutton = vl9Var.a;
        if (textbutton != null) {
            uj9 uj9Var = hl9Var.R3;
            if (uj9Var != null) {
                uj9Var.d();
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
                text = vi9Var.getText();
                if (text != null || text.getSpanStart(vl9Var) < 0) {
                }
                ym9 ym9Var = vl9Var.b;
                if (ym9Var != null && vl9Var.c == vi9Var) {
                    ym9Var.h = null;
                    ym9Var.a.a.f(vi9Var);
                    vl9Var.c = null;
                }
                text.removeSpan(vl9Var);
                vl9 vl9Var2 = new vl9(textbutton);
                vl9Var2.a(hl9Var.n3, hl9Var.o3, vi9Var);
                text.setSpan(vl9Var2, i, spanEnd, 33);
                ev3 ev3Var = vi9Var.U1;
                if (ev3Var != null) {
                    ev3Var.c();
                }
                vi9Var.w2 = true;
                vi9Var.invalidate();
                vi9Var.requestLayout();
                vi9Var.f();
                fl9Var.onContentChanged();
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
            text = vi9Var.getText();
            if (text != null) {
            }
        }
    }
}
