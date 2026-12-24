// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class is9 implements nw9, uq9 {
    public final /* synthetic */ ht9 a;

    public /* synthetic */ is9(ht9 ht9Var) {
        this.a = ht9Var;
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
    public final void a(wq9 wq9Var, vt9 vt9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        ht9 ht9Var = this.a;
        ft9 ft9Var = ht9Var.p3;
        Editable text2 = wq9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(vt9Var);
            spanEnd = text2.getSpanEnd(vt9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            ht9Var.s3(false);
            ft9Var.R(new gt9(ht9Var, wq9Var, i, spanEnd, vt9Var), wq9Var);
            return;
        }
        TL_iv.textButton textbutton = vt9Var.a;
        if (textbutton != null) {
            wr9 wr9Var = ht9Var.R3;
            if (wr9Var != null) {
                wr9Var.d();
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
                text = wq9Var.getText();
                if (text != null || text.getSpanStart(vt9Var) < 0) {
                }
                zu9 zu9Var = vt9Var.b;
                if (zu9Var != null && vt9Var.c == wq9Var) {
                    zu9Var.h = null;
                    zu9Var.a.a.h(wq9Var);
                    vt9Var.c = null;
                }
                text.removeSpan(vt9Var);
                vt9 vt9Var2 = new vt9(textbutton);
                vt9Var2.a(ht9Var.n3, ht9Var.o3, wq9Var);
                text.setSpan(vt9Var2, i, spanEnd, 33);
                xw3 xw3Var = wq9Var.U1;
                if (xw3Var != null) {
                    xw3Var.p();
                }
                wq9Var.w2 = true;
                wq9Var.invalidate();
                wq9Var.requestLayout();
                wq9Var.f();
                ft9Var.onContentChanged();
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
            text = wq9Var.getText();
            if (text != null) {
            }
        }
    }
}
