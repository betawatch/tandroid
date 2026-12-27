// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uy9 implements z2a, gx9 {
    public final /* synthetic */ uz9 a;

    public /* synthetic */ uy9(uz9 uz9Var) {
        this.a = uz9Var;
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
    public final void a(ix9 ix9Var, i0a i0aVar, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        uz9 uz9Var = this.a;
        sz9 sz9Var = uz9Var.s3;
        Editable text2 = ix9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(i0aVar);
            spanEnd = text2.getSpanEnd(i0aVar);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            uz9Var.t3(false);
            sz9Var.m0(new tz9(uz9Var, ix9Var, i, spanEnd, i0aVar), ix9Var);
            return;
        }
        TL_iv.textButton textbutton = i0aVar.a;
        if (textbutton != null) {
            iy9 iy9Var = uz9Var.U3;
            if (iy9Var != null) {
                iy9Var.d();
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
                text = ix9Var.getText();
                if (text != null || text.getSpanStart(i0aVar) < 0) {
                }
                l1a l1aVar = i0aVar.b;
                if (l1aVar != null && i0aVar.c == ix9Var) {
                    l1aVar.h = null;
                    l1aVar.a.a.h(ix9Var);
                    i0aVar.c = null;
                }
                text.removeSpan(i0aVar);
                i0a i0aVar2 = new i0a(textbutton);
                i0aVar2.a(uz9Var.q3, uz9Var.r3, ix9Var);
                text.setSpan(i0aVar2, i, spanEnd, 33);
                m04 m04Var = ix9Var.X1;
                if (m04Var != null) {
                    m04Var.h();
                }
                ix9Var.z2 = true;
                ix9Var.invalidate();
                ix9Var.requestLayout();
                ix9Var.f();
                sz9Var.onContentChanged();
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
            text = ix9Var.getText();
            if (text != null) {
            }
        }
    }
}
