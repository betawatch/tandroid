// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bz9 implements g3a, nx9 {
    public final /* synthetic */ b0a a;

    public /* synthetic */ bz9(b0a b0aVar) {
        this.a = b0aVar;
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
    public final void a(px9 px9Var, p0a p0aVar, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        b0a b0aVar = this.a;
        zz9 zz9Var = b0aVar.s3;
        Editable text2 = px9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(p0aVar);
            spanEnd = text2.getSpanEnd(p0aVar);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            b0aVar.s3(false);
            zz9Var.S(new a0a(b0aVar, px9Var, i, spanEnd, p0aVar), px9Var);
            return;
        }
        TL_iv.textButton textbutton = p0aVar.a;
        if (textbutton != null) {
            py9 py9Var = b0aVar.U3;
            if (py9Var != null) {
                py9Var.d();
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
                text = px9Var.getText();
                if (text != null || text.getSpanStart(p0aVar) < 0) {
                }
                s1a s1aVar = p0aVar.b;
                if (s1aVar != null && p0aVar.c == px9Var) {
                    s1aVar.h = null;
                    s1aVar.a.a.h(px9Var);
                    p0aVar.c = null;
                }
                text.removeSpan(p0aVar);
                p0a p0aVar2 = new p0a(textbutton);
                p0aVar2.a(b0aVar.q3, b0aVar.r3, px9Var);
                text.setSpan(p0aVar2, i, spanEnd, 33);
                r04 r04Var = px9Var.X1;
                if (r04Var != null) {
                    r04Var.u();
                }
                px9Var.z2 = true;
                px9Var.invalidate();
                px9Var.requestLayout();
                px9Var.f();
                zz9Var.onContentChanged();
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
            text = px9Var.getText();
            if (text != null) {
            }
        }
    }
}
