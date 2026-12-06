// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class oo9 implements ts9, cn9 {
    public final /* synthetic */ op9 a;

    public /* synthetic */ oo9(op9 op9Var) {
        this.a = op9Var;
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
    public final void a(en9 en9Var, cq9 cq9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        op9 op9Var = this.a;
        mp9 mp9Var = op9Var.q3;
        Editable text2 = en9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(cq9Var);
            spanEnd = text2.getSpanEnd(cq9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            op9Var.r3(false);
            mp9Var.C(new np9(op9Var, en9Var, i, spanEnd, cq9Var), en9Var);
            return;
        }
        TL_iv.textButton textbutton = cq9Var.a;
        if (textbutton != null) {
            co9 co9Var = op9Var.S3;
            if (co9Var != null) {
                co9Var.d();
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
                text = en9Var.getText();
                if (text != null || text.getSpanStart(cq9Var) < 0) {
                }
                fr9 fr9Var = cq9Var.b;
                if (fr9Var != null && cq9Var.c == en9Var) {
                    fr9Var.h = null;
                    fr9Var.a.a.h(en9Var);
                    cq9Var.c = null;
                }
                text.removeSpan(cq9Var);
                cq9 cq9Var2 = new cq9(textbutton);
                cq9Var2.a(op9Var.o3, op9Var.p3, en9Var);
                text.setSpan(cq9Var2, i, spanEnd, 33);
                dw3 dw3Var = en9Var.U1;
                if (dw3Var != null) {
                    dw3Var.n();
                }
                en9Var.w2 = true;
                en9Var.invalidate();
                en9Var.requestLayout();
                en9Var.f();
                mp9Var.onContentChanged();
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
            text = en9Var.getText();
            if (text != null) {
            }
        }
    }
}
