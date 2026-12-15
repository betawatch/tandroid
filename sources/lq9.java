// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lq9 implements qu9, xo9 {
    public final /* synthetic */ kr9 a;

    public /* synthetic */ lq9(kr9 kr9Var) {
        this.a = kr9Var;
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
    public final void a(zo9 zo9Var, yr9 yr9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        kr9 kr9Var = this.a;
        ir9 ir9Var = kr9Var.q3;
        Editable text2 = zo9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(yr9Var);
            spanEnd = text2.getSpanEnd(yr9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            kr9Var.r3(false);
            ir9Var.E(new jr9(kr9Var, zo9Var, i, spanEnd, yr9Var), zo9Var);
            return;
        }
        TL_iv.textButton textbutton = yr9Var.a;
        if (textbutton != null) {
            yp9 yp9Var = kr9Var.S3;
            if (yp9Var != null) {
                yp9Var.d();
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
                text = zo9Var.getText();
                if (text != null || text.getSpanStart(yr9Var) < 0) {
                }
                ct9 ct9Var = yr9Var.b;
                if (ct9Var != null && yr9Var.c == zo9Var) {
                    ct9Var.h = null;
                    ct9Var.a.a.h(zo9Var);
                    yr9Var.c = null;
                }
                text.removeSpan(yr9Var);
                yr9 yr9Var2 = new yr9(textbutton);
                yr9Var2.a(kr9Var.o3, kr9Var.p3, zo9Var);
                text.setSpan(yr9Var2, i, spanEnd, 33);
                ww3 ww3Var = zo9Var.U1;
                if (ww3Var != null) {
                    ww3Var.e();
                }
                zo9Var.w2 = true;
                zo9Var.invalidate();
                zo9Var.requestLayout();
                zo9Var.f();
                ir9Var.onContentChanged();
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
            text = zo9Var.getText();
            if (text != null) {
            }
        }
    }
}
