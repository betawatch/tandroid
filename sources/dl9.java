// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dl9 implements kp9, rj9 {
    public final /* synthetic */ em9 a;

    public /* synthetic */ dl9(em9 em9Var) {
        this.a = em9Var;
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
    public final void a(tj9 tj9Var, sm9 sm9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        em9 em9Var = this.a;
        cm9 cm9Var = em9Var.p3;
        Editable text2 = tj9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(sm9Var);
            spanEnd = text2.getSpanEnd(sm9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            em9Var.n3(false);
            cm9Var.J(new dm9(em9Var, tj9Var, i, spanEnd, sm9Var), tj9Var);
            return;
        }
        TL_iv.textButton textbutton = sm9Var.a;
        if (textbutton != null) {
            rk9 rk9Var = em9Var.R3;
            if (rk9Var != null) {
                rk9Var.d();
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
                text = tj9Var.getText();
                if (text != null || text.getSpanStart(sm9Var) < 0) {
                }
                vn9 vn9Var = sm9Var.b;
                if (vn9Var != null && sm9Var.c == tj9Var) {
                    vn9Var.h = null;
                    vn9Var.a.a.h(tj9Var);
                    sm9Var.c = null;
                }
                text.removeSpan(sm9Var);
                sm9 sm9Var2 = new sm9(textbutton);
                sm9Var2.a(em9Var.n3, em9Var.o3, tj9Var);
                text.setSpan(sm9Var2, i, spanEnd, 33);
                ju3 ju3Var = tj9Var.U1;
                if (ju3Var != null) {
                    ju3Var.n();
                }
                tj9Var.w2 = true;
                tj9Var.invalidate();
                tj9Var.requestLayout();
                tj9Var.f();
                cm9Var.onContentChanged();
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
            text = tj9Var.getText();
            if (text != null) {
            }
        }
    }
}
