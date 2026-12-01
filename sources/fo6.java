// default package

import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fo6 extends bwd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public fo6(TL_iv.PageBlock pageBlock) {
        this.b = pageBlock;
    }

    public static TL_iv.RichText x(TL_iv.textConcat textconcat) {
        return textconcat.texts.isEmpty() ? new TL_iv.textEmpty() : textconcat.texts.size() == 1 ? textconcat.texts.get(0) : textconcat;
    }

    @Override // bwd
    public final void a(uk0 uk0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(uk0Var);
        } finally {
            this.a--;
        }
    }

    @Override // bwd
    public final void b(s11 s11Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(s11Var);
        } finally {
            this.a--;
        }
    }

    @Override // bwd
    public final void c(al2 al2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = io6.l(al2Var.h);
        w(textfixed);
    }

    @Override // bwd
    public final void d(m63 m63Var) {
        if (m63Var instanceof yhb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(m63Var);
            w(textstrike);
        } else if (m63Var instanceof zx5) {
            w(io6.h(((zx5) m63Var).g));
        } else {
            v(m63Var);
        }
    }

    @Override // bwd
    public final void e(y34 y34Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(y34Var);
        w(textitalic);
    }

    @Override // bwd
    public final void i(ep5 ep5Var) {
        w(y(ep5Var));
    }

    @Override // bwd
    public final void k(ga6 ga6Var) {
        if (!(ga6Var instanceof wx5)) {
            v(ga6Var);
            return;
        }
        if (!this.c.texts.isEmpty()) {
            w(io6.l("\n"));
        }
        w(io6.h(((wx5) ga6Var).g));
        w(io6.l("\n"));
    }

    @Override // bwd
    public final void l(na6 na6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(na6Var);
        } finally {
            this.a--;
        }
    }

    @Override // bwd
    public final void m(ky7 ky7Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(ky7Var);
        } finally {
            this.a--;
        }
    }

    @Override // bwd
    public final void n(i28 i28Var) {
        if (!this.c.texts.isEmpty()) {
            w(io6.l("\n\n"));
        }
        v(i28Var);
    }

    @Override // bwd
    public final void o(tpb tpbVar) {
        w(io6.l(tpbVar.g));
    }

    @Override // bwd
    public final void q(al2 al2Var) {
        w(io6.l(al2Var.h));
    }

    @Override // bwd
    public final void r(y34 y34Var) {
        w(io6.l("\n"));
    }

    @Override // bwd
    public final void s(ep5 ep5Var) {
        String str = ep5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(ep5Var);
            textemail.email = trim.substring(7);
            w(textemail);
            return;
        }
        if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(ep5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
            return;
        }
        TL_iv.RichText texturl = new TL_iv.textUrl();
        texturl.text = y(ep5Var);
        texturl.url = trim;
        w(texturl);
    }

    @Override // bwd
    public final void t(y34 y34Var) {
        w(io6.l(this.b instanceof TL_iv.pageBlockBlockquote ? "\n" : " "));
    }

    @Override // bwd
    public final void u(y34 y34Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(y34Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(fm6 fm6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(fm6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
