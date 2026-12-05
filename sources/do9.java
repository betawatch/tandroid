// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class do9 implements is9, rm9 {
    public final /* synthetic */ dp9 a;

    public /* synthetic */ do9(dp9 dp9Var) {
        this.a = dp9Var;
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
    public final void a(tm9 tm9Var, rp9 rp9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        dp9 dp9Var = this.a;
        bp9 bp9Var = dp9Var.p3;
        Editable text2 = tm9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(rp9Var);
            spanEnd = text2.getSpanEnd(rp9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            dp9Var.q3(false);
            bp9Var.u(new cp9(dp9Var, tm9Var, i, spanEnd, rp9Var), tm9Var);
            return;
        }
        TL_iv.textButton textbutton = rp9Var.a;
        if (textbutton != null) {
            rn9 rn9Var = dp9Var.R3;
            if (rn9Var != null) {
                rn9Var.d();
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
                text = tm9Var.getText();
                if (text != null || text.getSpanStart(rp9Var) < 0) {
                }
                uq9 uq9Var = rp9Var.b;
                if (uq9Var != null && rp9Var.c == tm9Var) {
                    uq9Var.h = null;
                    uq9Var.a.a.h(tm9Var);
                    rp9Var.c = null;
                }
                text.removeSpan(rp9Var);
                rp9 rp9Var2 = new rp9(textbutton);
                rp9Var2.a(dp9Var.n3, dp9Var.o3, tm9Var);
                text.setSpan(rp9Var2, i, spanEnd, 33);
                zv3 zv3Var = tm9Var.U1;
                if (zv3Var != null) {
                    zv3Var.e();
                }
                tm9Var.w2 = true;
                tm9Var.invalidate();
                tm9Var.requestLayout();
                tm9Var.f();
                bp9Var.onContentChanged();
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
            text = tm9Var.getText();
            if (text != null) {
            }
        }
    }
}
