// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gq9 implements mu9, to9 {
    public final /* synthetic */ gr9 a;

    public /* synthetic */ gq9(gr9 gr9Var) {
        this.a = gr9Var;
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
    public final void a(vo9 vo9Var, ur9 ur9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        gr9 gr9Var = this.a;
        er9 er9Var = gr9Var.q3;
        Editable text2 = vo9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(ur9Var);
            spanEnd = text2.getSpanEnd(ur9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            gr9Var.r3(false);
            er9Var.E(new fr9(gr9Var, vo9Var, i, spanEnd, ur9Var), vo9Var);
            return;
        }
        TL_iv.textButton textbutton = ur9Var.a;
        if (textbutton != null) {
            tp9 tp9Var = gr9Var.S3;
            if (tp9Var != null) {
                tp9Var.d();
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
                text = vo9Var.getText();
                if (text != null || text.getSpanStart(ur9Var) < 0) {
                }
                ys9 ys9Var = ur9Var.b;
                if (ys9Var != null && ur9Var.c == vo9Var) {
                    ys9Var.h = null;
                    ys9Var.a.a.h(vo9Var);
                    ur9Var.c = null;
                }
                text.removeSpan(ur9Var);
                ur9 ur9Var2 = new ur9(textbutton);
                ur9Var2.a(gr9Var.o3, gr9Var.p3, vo9Var);
                text.setSpan(ur9Var2, i, spanEnd, 33);
                tw3 tw3Var = vo9Var.U1;
                if (tw3Var != null) {
                    tw3Var.e();
                }
                vo9Var.w2 = true;
                vo9Var.invalidate();
                vo9Var.requestLayout();
                vo9Var.f();
                er9Var.onContentChanged();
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
            text = vo9Var.getText();
            if (text != null) {
            }
        }
    }
}
