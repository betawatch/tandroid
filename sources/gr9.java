// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class gr9 implements lv9, up9 {
    public final /* synthetic */ fs9 a;

    public /* synthetic */ gr9(fs9 fs9Var) {
        this.a = fs9Var;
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
    public final void a(wp9 wp9Var, ts9 ts9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        fs9 fs9Var = this.a;
        ds9 ds9Var = fs9Var.s3;
        Editable text2 = wp9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(ts9Var);
            spanEnd = text2.getSpanEnd(ts9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            fs9Var.t3(false);
            ds9Var.V(new es9(fs9Var, wp9Var, i, spanEnd, ts9Var), wp9Var);
            return;
        }
        TL_iv.textButton textbutton = ts9Var.a;
        if (textbutton != null) {
            uq9 uq9Var = fs9Var.U3;
            if (uq9Var != null) {
                uq9Var.d();
            }
            poc pocVar = textbutton.style;
            if (pocVar != null) {
                if (pocVar.bg_primary) {
                    c = 2;
                } else if (pocVar.bg_danger) {
                    c = 3;
                } else if (pocVar.bg_success) {
                    c = 0;
                }
                if (pocVar == null) {
                    pocVar = new poc();
                }
                pocVar.flags = 0;
                pocVar.bg_primary = c != 1;
                pocVar.bg_danger = c != 2;
                pocVar.bg_success = c != 3;
                pocVar.link = false;
                textbutton.style = pocVar;
                text = wp9Var.getText();
                if (text != null || text.getSpanStart(ts9Var) < 0) {
                }
                wt9 wt9Var = ts9Var.b;
                if (wt9Var != null && ts9Var.c == wp9Var) {
                    wt9Var.h = null;
                    wt9Var.a.a.h(wp9Var);
                    ts9Var.c = null;
                }
                text.removeSpan(ts9Var);
                ts9 ts9Var2 = new ts9(textbutton);
                ts9Var2.a(fs9Var.q3, fs9Var.r3, wp9Var);
                text.setSpan(ts9Var2, i, spanEnd, 33);
                mx3 mx3Var = wp9Var.X1;
                if (mx3Var != null) {
                    mx3Var.l();
                }
                wp9Var.z2 = true;
                wp9Var.invalidate();
                wp9Var.requestLayout();
                wp9Var.f();
                ds9Var.onContentChanged();
                return;
            }
            c = 1;
            if (pocVar == null) {
            }
            pocVar.flags = 0;
            pocVar.bg_primary = c != 1;
            pocVar.bg_danger = c != 2;
            pocVar.bg_success = c != 3;
            pocVar.link = false;
            textbutton.style = pocVar;
            text = wp9Var.getText();
            if (text != null) {
            }
        }
    }
}
