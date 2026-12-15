// default package

import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ur6 extends n1e {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public ur6(TL_iv.PageBlock pageBlock) {
        this.b = pageBlock;
    }

    public static TL_iv.RichText x(TL_iv.textConcat textconcat) {
        return textconcat.texts.isEmpty() ? new TL_iv.textEmpty() : textconcat.texts.size() == 1 ? textconcat.texts.get(0) : textconcat;
    }

    @Override // n1e
    public final void a(tl0 tl0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(tl0Var);
        } finally {
            this.a--;
        }
    }

    @Override // n1e
    public final void b(p21 p21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(p21Var);
        } finally {
            this.a--;
        }
    }

    @Override // n1e
    public final void c(im2 im2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = xr6.l(im2Var.h);
        w(textfixed);
    }

    @Override // n1e
    public final void d(b83 b83Var) {
        if (b83Var instanceof cnb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(b83Var);
            w(textstrike);
        } else if (b83Var instanceof m16) {
            w(xr6.h(((m16) b83Var).g));
        } else {
            v(b83Var);
        }
    }

    @Override // n1e
    public final void e(q54 q54Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(q54Var);
        w(textitalic);
    }

    @Override // n1e
    public final void i(qs5 qs5Var) {
        w(y(qs5Var));
    }

    @Override // n1e
    public final void k(vd6 vd6Var) {
        if (!(vd6Var instanceof j16)) {
            v(vd6Var);
            return;
        }
        if (!this.c.texts.isEmpty()) {
            w(xr6.l("\n"));
        }
        w(xr6.h(((j16) vd6Var).g));
        w(xr6.l("\n"));
    }

    @Override // n1e
    public final void l(ce6 ce6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(ce6Var);
        } finally {
            this.a--;
        }
    }

    @Override // n1e
    public final void m(u28 u28Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(u28Var);
        } finally {
            this.a--;
        }
    }

    @Override // n1e
    public final void n(r68 r68Var) {
        if (!this.c.texts.isEmpty()) {
            w(xr6.l("\n\n"));
        }
        v(r68Var);
    }

    @Override // n1e
    public final void o(yub yubVar) {
        w(xr6.l(yubVar.g));
    }

    @Override // n1e
    public final void q(im2 im2Var) {
        w(xr6.l(im2Var.h));
    }

    @Override // n1e
    public final void r(q54 q54Var) {
        w(xr6.l("\n"));
    }

    @Override // n1e
    public final void s(qs5 qs5Var) {
        String str = qs5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(qs5Var);
            textemail.email = trim.substring(7);
            w(textemail);
            return;
        }
        if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(qs5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
            return;
        }
        TL_iv.RichText texturl = new TL_iv.textUrl();
        texturl.text = y(qs5Var);
        texturl.url = trim;
        w(texturl);
    }

    @Override // n1e
    public final void t(q54 q54Var) {
        w(xr6.l(this.b instanceof TL_iv.pageBlockBlockquote ? "\n" : " "));
    }

    @Override // n1e
    public final void u(q54 q54Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(q54Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(up6 up6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(up6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
