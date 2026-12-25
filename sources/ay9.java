// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ay9 implements f2a, nw9 {
    public final /* synthetic */ az9 a;

    public /* synthetic */ ay9(az9 az9Var) {
        this.a = az9Var;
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
    public final void a(pw9 pw9Var, oz9 oz9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        az9 az9Var = this.a;
        yy9 yy9Var = az9Var.s3;
        Editable text2 = pw9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(oz9Var);
            spanEnd = text2.getSpanEnd(oz9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            az9Var.t3(false);
            yy9Var.S(new zy9(az9Var, pw9Var, i, spanEnd, oz9Var), pw9Var);
            return;
        }
        TL_iv.textButton textbutton = oz9Var.a;
        if (textbutton != null) {
            ox9 ox9Var = az9Var.U3;
            if (ox9Var != null) {
                ox9Var.d();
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
                text = pw9Var.getText();
                if (text != null || text.getSpanStart(oz9Var) < 0) {
                }
                r0a r0aVar = oz9Var.b;
                if (r0aVar != null && oz9Var.c == pw9Var) {
                    r0aVar.h = null;
                    r0aVar.a.a.h(pw9Var);
                    oz9Var.c = null;
                }
                text.removeSpan(oz9Var);
                oz9 oz9Var2 = new oz9(textbutton);
                oz9Var2.a(az9Var.q3, az9Var.r3, pw9Var);
                text.setSpan(oz9Var2, i, spanEnd, 33);
                p04 p04Var = pw9Var.X1;
                if (p04Var != null) {
                    p04Var.u();
                }
                pw9Var.z2 = true;
                pw9Var.invalidate();
                pw9Var.requestLayout();
                pw9Var.f();
                yy9Var.onContentChanged();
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
            text = pw9Var.getText();
            if (text != null) {
            }
        }
    }
}
