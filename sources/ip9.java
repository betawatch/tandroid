// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ip9 implements ot9, wn9 {
    public final /* synthetic */ jq9 a;

    public /* synthetic */ ip9(jq9 jq9Var) {
        this.a = jq9Var;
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
    public final void a(yn9 yn9Var, xq9 xq9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        jq9 jq9Var = this.a;
        hq9 hq9Var = jq9Var.q3;
        Editable text2 = yn9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(xq9Var);
            spanEnd = text2.getSpanEnd(xq9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            jq9Var.r3(false);
            hq9Var.v(new iq9(jq9Var, yn9Var, i, spanEnd, xq9Var), yn9Var);
            return;
        }
        TL_iv.textButton textbutton = xq9Var.a;
        if (textbutton != null) {
            wo9 wo9Var = jq9Var.S3;
            if (wo9Var != null) {
                wo9Var.d();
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
                text = yn9Var.getText();
                if (text != null || text.getSpanStart(xq9Var) < 0) {
                }
                as9 as9Var = xq9Var.b;
                if (as9Var != null && xq9Var.c == yn9Var) {
                    as9Var.h = null;
                    as9Var.a.a.h(yn9Var);
                    xq9Var.c = null;
                }
                text.removeSpan(xq9Var);
                xq9 xq9Var2 = new xq9(textbutton);
                xq9Var2.a(jq9Var.o3, jq9Var.p3, yn9Var);
                text.setSpan(xq9Var2, i, spanEnd, 33);
                hw3 hw3Var = yn9Var.U1;
                if (hw3Var != null) {
                    hw3Var.o();
                }
                yn9Var.w2 = true;
                yn9Var.invalidate();
                yn9Var.requestLayout();
                yn9Var.f();
                hq9Var.onContentChanged();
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
            text = yn9Var.getText();
            if (text != null) {
            }
        }
    }
}
