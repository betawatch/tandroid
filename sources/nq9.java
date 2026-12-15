// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nq9 implements tu9, zo9 {
    public final /* synthetic */ mr9 a;

    public /* synthetic */ nq9(mr9 mr9Var) {
        this.a = mr9Var;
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
    public final void a(bp9 bp9Var, as9 as9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        mr9 mr9Var = this.a;
        kr9 kr9Var = mr9Var.q3;
        Editable text2 = bp9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(as9Var);
            spanEnd = text2.getSpanEnd(as9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            mr9Var.r3(false);
            kr9Var.E(new lr9(mr9Var, bp9Var, i, spanEnd, as9Var), bp9Var);
            return;
        }
        TL_iv.textButton textbutton = as9Var.a;
        if (textbutton != null) {
            aq9 aq9Var = mr9Var.S3;
            if (aq9Var != null) {
                aq9Var.d();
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
                text = bp9Var.getText();
                if (text != null || text.getSpanStart(as9Var) < 0) {
                }
                et9 et9Var = as9Var.b;
                if (et9Var != null && as9Var.c == bp9Var) {
                    et9Var.h = null;
                    et9Var.a.a.h(bp9Var);
                    as9Var.c = null;
                }
                text.removeSpan(as9Var);
                as9 as9Var2 = new as9(textbutton);
                as9Var2.a(mr9Var.o3, mr9Var.p3, bp9Var);
                text.setSpan(as9Var2, i, spanEnd, 33);
                ww3 ww3Var = bp9Var.U1;
                if (ww3Var != null) {
                    ww3Var.e();
                }
                bp9Var.w2 = true;
                bp9Var.invalidate();
                bp9Var.requestLayout();
                bp9Var.f();
                kr9Var.onContentChanged();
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
            text = bp9Var.getText();
            if (text != null) {
            }
        }
    }
}
