// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class pl9 implements qp9, ek9 {
    public final /* synthetic */ om9 a;

    public /* synthetic */ pl9(om9 om9Var) {
        this.a = om9Var;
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
    public final void a(gk9 gk9Var, cn9 cn9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        om9 om9Var = this.a;
        mm9 mm9Var = om9Var.s3;
        Editable text2 = gk9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(cn9Var);
            spanEnd = text2.getSpanEnd(cn9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            om9Var.t3(false);
            mm9Var.R(new nm9(om9Var, gk9Var, i, spanEnd, cn9Var), gk9Var);
            return;
        }
        TL_iv.textButton textbutton = cn9Var.a;
        if (textbutton != null) {
            dl9 dl9Var = om9Var.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            src srcVar = textbutton.style;
            if (srcVar != null) {
                if (srcVar.bg_primary) {
                    c = 2;
                } else if (srcVar.bg_danger) {
                    c = 3;
                } else if (srcVar.bg_success) {
                    c = 0;
                }
                if (srcVar == null) {
                    srcVar = new src();
                }
                srcVar.flags = 0;
                srcVar.bg_primary = c != 1;
                srcVar.bg_danger = c != 2;
                srcVar.bg_success = c != 3;
                srcVar.link = false;
                textbutton.style = srcVar;
                text = gk9Var.getText();
                if (text != null || text.getSpanStart(cn9Var) < 0) {
                }
                eo9 eo9Var = cn9Var.b;
                if (eo9Var != null && cn9Var.c == gk9Var) {
                    eo9Var.h = null;
                    eo9Var.a.a.h(gk9Var);
                    cn9Var.c = null;
                }
                text.removeSpan(cn9Var);
                cn9 cn9Var2 = new cn9(textbutton);
                cn9Var2.a(om9Var.q3, om9Var.r3, gk9Var);
                text.setSpan(cn9Var2, i, spanEnd, 33);
                vv3 vv3Var = gk9Var.X1;
                if (vv3Var != null) {
                    vv3Var.l();
                }
                gk9Var.z2 = true;
                gk9Var.invalidate();
                gk9Var.requestLayout();
                gk9Var.f();
                mm9Var.onContentChanged();
                return;
            }
            c = 1;
            if (srcVar == null) {
            }
            srcVar.flags = 0;
            srcVar.bg_primary = c != 1;
            srcVar.bg_danger = c != 2;
            srcVar.bg_success = c != 3;
            srcVar.link = false;
            textbutton.style = srcVar;
            text = gk9Var.getText();
            if (text != null) {
            }
        }
    }
}
