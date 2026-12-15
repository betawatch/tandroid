// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kq9 implements pu9, wo9 {
    public final /* synthetic */ jr9 a;

    public /* synthetic */ kq9(jr9 jr9Var) {
        this.a = jr9Var;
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
    public final void a(yo9 yo9Var, xr9 xr9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        jr9 jr9Var = this.a;
        hr9 hr9Var = jr9Var.q3;
        Editable text2 = yo9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(xr9Var);
            spanEnd = text2.getSpanEnd(xr9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            jr9Var.r3(false);
            hr9Var.E(new ir9(jr9Var, yo9Var, i, spanEnd, xr9Var), yo9Var);
            return;
        }
        TL_iv.textButton textbutton = xr9Var.a;
        if (textbutton != null) {
            xp9 xp9Var = jr9Var.S3;
            if (xp9Var != null) {
                xp9Var.d();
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
                text = yo9Var.getText();
                if (text != null || text.getSpanStart(xr9Var) < 0) {
                }
                bt9 bt9Var = xr9Var.b;
                if (bt9Var != null && xr9Var.c == yo9Var) {
                    bt9Var.h = null;
                    bt9Var.a.a.h(yo9Var);
                    xr9Var.c = null;
                }
                text.removeSpan(xr9Var);
                xr9 xr9Var2 = new xr9(textbutton);
                xr9Var2.a(jr9Var.o3, jr9Var.p3, yo9Var);
                text.setSpan(xr9Var2, i, spanEnd, 33);
                vw3 vw3Var = yo9Var.U1;
                if (vw3Var != null) {
                    vw3Var.e();
                }
                yo9Var.w2 = true;
                yo9Var.invalidate();
                yo9Var.requestLayout();
                yo9Var.f();
                hr9Var.onContentChanged();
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
            text = yo9Var.getText();
            if (text != null) {
            }
        }
    }
}
