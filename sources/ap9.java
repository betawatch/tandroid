// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ap9 implements ht9, nn9 {
    public final /* synthetic */ cq9 a;

    public /* synthetic */ ap9(cq9 cq9Var) {
        this.a = cq9Var;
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
    public final void a(pn9 pn9Var, qq9 qq9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        cq9 cq9Var = this.a;
        aq9 aq9Var = cq9Var.q3;
        Editable text2 = pn9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(qq9Var);
            spanEnd = text2.getSpanEnd(qq9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            cq9Var.r3(false);
            aq9Var.D(new bq9(cq9Var, pn9Var, i, spanEnd, qq9Var), pn9Var);
            return;
        }
        TL_iv.textButton textbutton = qq9Var.a;
        if (textbutton != null) {
            oo9 oo9Var = cq9Var.S3;
            if (oo9Var != null) {
                oo9Var.d();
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
                text = pn9Var.getText();
                if (text != null || text.getSpanStart(qq9Var) < 0) {
                }
                tr9 tr9Var = qq9Var.b;
                if (tr9Var != null && qq9Var.c == pn9Var) {
                    tr9Var.h = null;
                    tr9Var.a.a.h(pn9Var);
                    qq9Var.c = null;
                }
                text.removeSpan(qq9Var);
                qq9 qq9Var2 = new qq9(textbutton);
                qq9Var2.a(cq9Var.o3, cq9Var.p3, pn9Var);
                text.setSpan(qq9Var2, i, spanEnd, 33);
                fw3 fw3Var = pn9Var.U1;
                if (fw3Var != null) {
                    fw3Var.l();
                }
                pn9Var.w2 = true;
                pn9Var.invalidate();
                pn9Var.requestLayout();
                pn9Var.f();
                aq9Var.onContentChanged();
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
            text = pn9Var.getText();
            if (text != null) {
            }
        }
    }
}
