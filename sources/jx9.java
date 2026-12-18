// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jx9 implements q1a, wv9 {
    public final /* synthetic */ ky9 a;

    public /* synthetic */ jx9(ky9 ky9Var) {
        this.a = ky9Var;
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
    public final void a(yv9 yv9Var, yy9 yy9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        ky9 ky9Var = this.a;
        iy9 iy9Var = ky9Var.t3;
        Editable text2 = yv9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(yy9Var);
            spanEnd = text2.getSpanEnd(yy9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            ky9Var.r3(false);
            iy9Var.J(new jy9(ky9Var, yv9Var, i, spanEnd, yy9Var), yv9Var);
            return;
        }
        TL_iv.textButton textbutton = yy9Var.a;
        if (textbutton != null) {
            xw9 xw9Var = ky9Var.V3;
            if (xw9Var != null) {
                xw9Var.d();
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
                text = yv9Var.getText();
                if (text != null || text.getSpanStart(yy9Var) < 0) {
                }
                b0a b0aVar = yy9Var.b;
                if (b0aVar != null && yy9Var.c == yv9Var) {
                    b0aVar.h = null;
                    b0aVar.a.a.h(yv9Var);
                    yy9Var.c = null;
                }
                text.removeSpan(yy9Var);
                yy9 yy9Var2 = new yy9(textbutton);
                yy9Var2.a(ky9Var.r3, ky9Var.s3, yv9Var);
                text.setSpan(yy9Var2, i, spanEnd, 33);
                jz3 jz3Var = yv9Var.X1;
                if (jz3Var != null) {
                    jz3Var.i();
                }
                yv9Var.z2 = true;
                yv9Var.invalidate();
                yv9Var.requestLayout();
                yv9Var.f();
                iy9Var.onContentChanged();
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
            text = yv9Var.getText();
            if (text != null) {
            }
        }
    }
}
