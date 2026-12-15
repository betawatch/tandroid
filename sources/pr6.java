// default package

import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pr6 extends z0e {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public pr6(TL_iv.PageBlock pageBlock) {
        this.b = pageBlock;
    }

    public static TL_iv.RichText x(TL_iv.textConcat textconcat) {
        return textconcat.texts.isEmpty() ? new TL_iv.textEmpty() : textconcat.texts.size() == 1 ? textconcat.texts.get(0) : textconcat;
    }

    @Override // z0e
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

    @Override // z0e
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

    @Override // z0e
    public final void c(im2 im2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = sr6.l(im2Var.h);
        w(textfixed);
    }

    @Override // z0e
    public final void d(b83 b83Var) {
        if (b83Var instanceof qmb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(b83Var);
            w(textstrike);
        } else if (b83Var instanceof h16) {
            w(sr6.h(((h16) b83Var).g));
        } else {
            v(b83Var);
        }
    }

    @Override // z0e
    public final void e(n54 n54Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(n54Var);
        w(textitalic);
    }

    @Override // z0e
    public final void i(ls5 ls5Var) {
        w(y(ls5Var));
    }

    @Override // z0e
    public final void k(qd6 qd6Var) {
        if (!(qd6Var instanceof e16)) {
            v(qd6Var);
            return;
        }
        if (!this.c.texts.isEmpty()) {
            w(sr6.l("\n"));
        }
        w(sr6.h(((e16) qd6Var).g));
        w(sr6.l("\n"));
    }

    @Override // z0e
    public final void l(xd6 xd6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(xd6Var);
        } finally {
            this.a--;
        }
    }

    @Override // z0e
    public final void m(m28 m28Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(m28Var);
        } finally {
            this.a--;
        }
    }

    @Override // z0e
    public final void n(l68 l68Var) {
        if (!this.c.texts.isEmpty()) {
            w(sr6.l("\n\n"));
        }
        v(l68Var);
    }

    @Override // z0e
    public final void o(nub nubVar) {
        w(sr6.l(nubVar.g));
    }

    @Override // z0e
    public final void q(im2 im2Var) {
        w(sr6.l(im2Var.h));
    }

    @Override // z0e
    public final void r(n54 n54Var) {
        w(sr6.l("\n"));
    }

    @Override // z0e
    public final void s(ls5 ls5Var) {
        String str = ls5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(ls5Var);
            textemail.email = trim.substring(7);
            w(textemail);
            return;
        }
        if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(ls5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
            return;
        }
        TL_iv.RichText texturl = new TL_iv.textUrl();
        texturl.text = y(ls5Var);
        texturl.url = trim;
        w(texturl);
    }

    @Override // z0e
    public final void t(n54 n54Var) {
        w(sr6.l(this.b instanceof TL_iv.pageBlockBlockquote ? "\n" : " "));
    }

    @Override // z0e
    public final void u(n54 n54Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(n54Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(pp6 pp6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(pp6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
