// default package

import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dy6 extends iwf {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public dy6(TL_iv.PageBlock pageBlock) {
        this.b = pageBlock;
    }

    public static TL_iv.RichText x(TL_iv.textConcat textconcat) {
        return textconcat.texts.isEmpty() ? new TL_iv.textEmpty() : textconcat.texts.size() == 1 ? textconcat.texts.get(0) : textconcat;
    }

    @Override // iwf
    public final void a(gn0 gn0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(gn0Var);
        } finally {
            this.a--;
        }
    }

    @Override // iwf
    public final void b(a41 a41Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(a41Var);
        } finally {
            this.a--;
        }
    }

    @Override // iwf
    public final void c(fo2 fo2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = gy6.l(fo2Var.h);
        w(textfixed);
    }

    @Override // iwf
    public final void d(y93 y93Var) {
        if (y93Var instanceof qvb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(y93Var);
            w(textstrike);
        } else if (y93Var instanceof p76) {
            w(gy6.h(((p76) y93Var).g));
        } else {
            v(y93Var);
        }
    }

    @Override // iwf
    public final void e(j94 j94Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(j94Var);
        w(textitalic);
    }

    @Override // iwf
    public final void i(ey5 ey5Var) {
        w(y(ey5Var));
    }

    @Override // iwf
    public final void k(ak6 ak6Var) {
        if (!(ak6Var instanceof m76)) {
            v(ak6Var);
            return;
        }
        if (!this.c.texts.isEmpty()) {
            w(gy6.l("\n"));
        }
        w(gy6.h(((m76) ak6Var).g));
        w(gy6.l("\n"));
    }

    @Override // iwf
    public final void l(hk6 hk6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(hk6Var);
        } finally {
            this.a--;
        }
    }

    @Override // iwf
    public final void m(r98 r98Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(r98Var);
        } finally {
            this.a--;
        }
    }

    @Override // iwf
    public final void n(pd8 pd8Var) {
        if (!this.c.texts.isEmpty()) {
            w(gy6.l("\n\n"));
        }
        v(pd8Var);
    }

    @Override // iwf
    public final void o(wmd wmdVar) {
        w(gy6.l(wmdVar.g));
    }

    @Override // iwf
    public final void q(fo2 fo2Var) {
        w(gy6.l(fo2Var.h));
    }

    @Override // iwf
    public final void r(j94 j94Var) {
        w(gy6.l("\n"));
    }

    @Override // iwf
    public final void s(ey5 ey5Var) {
        String str = ey5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(ey5Var);
            textemail.email = trim.substring(7);
            w(textemail);
            return;
        }
        if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(ey5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
            return;
        }
        TL_iv.RichText texturl = new TL_iv.textUrl();
        texturl.text = y(ey5Var);
        texturl.url = trim;
        w(texturl);
    }

    @Override // iwf
    public final void t(j94 j94Var) {
        w(gy6.l(this.b instanceof TL_iv.pageBlockBlockquote ? "\n" : " "));
    }

    @Override // iwf
    public final void u(j94 j94Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(j94Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(cw6 cw6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(cw6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
