// default package

import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jp6 extends qyd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public jp6(TL_iv.PageBlock pageBlock) {
        this.b = pageBlock;
    }

    public static TL_iv.RichText x(TL_iv.textConcat textconcat) {
        return textconcat.texts.isEmpty() ? new TL_iv.textEmpty() : textconcat.texts.size() == 1 ? textconcat.texts.get(0) : textconcat;
    }

    @Override // qyd
    public final void a(hl0 hl0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(hl0Var);
        } finally {
            this.a--;
        }
    }

    @Override // qyd
    public final void b(f21 f21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(f21Var);
        } finally {
            this.a--;
        }
    }

    @Override // qyd
    public final void c(nl2 nl2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = mp6.l(nl2Var.h);
        w(textfixed);
    }

    @Override // qyd
    public final void d(f73 f73Var) {
        if (f73Var instanceof fkb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(f73Var);
            w(textstrike);
        } else if (f73Var instanceof ez5) {
            w(mp6.h(((ez5) f73Var).g));
        } else {
            v(f73Var);
        }
    }

    @Override // qyd
    public final void e(t44 t44Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(t44Var);
        w(textitalic);
    }

    @Override // qyd
    public final void i(gq5 gq5Var) {
        w(y(gq5Var));
    }

    @Override // qyd
    public final void k(lb6 lb6Var) {
        if (!(lb6Var instanceof bz5)) {
            v(lb6Var);
            return;
        }
        if (!this.c.texts.isEmpty()) {
            w(mp6.l("\n"));
        }
        w(mp6.h(((bz5) lb6Var).g));
        w(mp6.l("\n"));
    }

    @Override // qyd
    public final void l(sb6 sb6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(sb6Var);
        } finally {
            this.a--;
        }
    }

    @Override // qyd
    public final void m(j08 j08Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(j08Var);
        } finally {
            this.a--;
        }
    }

    @Override // qyd
    public final void n(h48 h48Var) {
        if (!this.c.texts.isEmpty()) {
            w(mp6.l("\n\n"));
        }
        v(h48Var);
    }

    @Override // qyd
    public final void o(bsb bsbVar) {
        w(mp6.l(bsbVar.g));
    }

    @Override // qyd
    public final void q(nl2 nl2Var) {
        w(mp6.l(nl2Var.h));
    }

    @Override // qyd
    public final void r(t44 t44Var) {
        w(mp6.l("\n"));
    }

    @Override // qyd
    public final void s(gq5 gq5Var) {
        String str = gq5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(gq5Var);
            textemail.email = trim.substring(7);
            w(textemail);
            return;
        }
        if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(gq5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
            return;
        }
        TL_iv.RichText texturl = new TL_iv.textUrl();
        texturl.text = y(gq5Var);
        texturl.url = trim;
        w(texturl);
    }

    @Override // qyd
    public final void t(t44 t44Var) {
        w(mp6.l(this.b instanceof TL_iv.pageBlockBlockquote ? "\n" : " "));
    }

    @Override // qyd
    public final void u(t44 t44Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(t44Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(jn6 jn6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(jn6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
