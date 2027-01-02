// default package

import android.text.Editable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class rh9 implements kl9, ig9 {
    public final /* synthetic */ ni9 a;

    public /* synthetic */ rh9(ni9 ni9Var) {
        this.a = ni9Var;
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
    public final void a(kg9 kg9Var, zi9 zi9Var, boolean z) {
        int spanEnd;
        int i;
        char c;
        Editable text;
        ni9 ni9Var = this.a;
        mi9 mi9Var = ni9Var.s3;
        Editable text2 = kg9Var.getText();
        if (text2 == null) {
            i = -1;
            spanEnd = -1;
        } else {
            int spanStart = text2.getSpanStart(zi9Var);
            spanEnd = text2.getSpanEnd(zi9Var);
            i = spanStart;
        }
        if (i < 0 || spanEnd <= i) {
            return;
        }
        if (z) {
            ni9Var.t3(false);
            mi9Var.j(new u76(ni9Var, kg9Var, i, spanEnd, zi9Var), kg9Var);
            return;
        }
        yrc yrcVar = zi9Var.a;
        if (yrcVar != null) {
            gh9 gh9Var = ni9Var.U3;
            if (gh9Var != null) {
                gh9Var.d();
            }
            orc orcVar = yrcVar.style;
            if (orcVar != null) {
                if (orcVar.bg_primary) {
                    c = 2;
                } else if (orcVar.bg_danger) {
                    c = 3;
                } else if (orcVar.bg_success) {
                    c = 0;
                }
                if (orcVar == null) {
                    orcVar = new orc();
                }
                orcVar.flags = 0;
                orcVar.bg_primary = c != 1;
                orcVar.bg_danger = c != 2;
                orcVar.bg_success = c != 3;
                orcVar.link = false;
                yrcVar.style = orcVar;
                text = kg9Var.getText();
                if (text != null || text.getSpanStart(zi9Var) < 0) {
                }
                zj9 zj9Var = zi9Var.b;
                if (zj9Var != null && zi9Var.c == kg9Var) {
                    zj9Var.h = null;
                    zj9Var.a.a.f(kg9Var);
                    zi9Var.c = null;
                }
                text.removeSpan(zi9Var);
                zi9 zi9Var2 = new zi9(yrcVar);
                zi9Var2.a(ni9Var.q3, ni9Var.r3, kg9Var);
                text.setSpan(zi9Var2, i, spanEnd, 33);
                mu3 mu3Var = kg9Var.X1;
                if (mu3Var != null) {
                    mu3Var.i();
                }
                kg9Var.z2 = true;
                kg9Var.invalidate();
                kg9Var.requestLayout();
                kg9Var.f();
                mi9Var.onContentChanged();
                return;
            }
            c = 1;
            if (orcVar == null) {
            }
            orcVar.flags = 0;
            orcVar.bg_primary = c != 1;
            orcVar.bg_danger = c != 2;
            orcVar.bg_success = c != 3;
            orcVar.link = false;
            yrcVar.style = orcVar;
            text = kg9Var.getText();
            if (text != null) {
            }
        }
    }
}
