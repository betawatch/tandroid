// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fp6 extends mzg {
    public int a;
    public final wjc b;
    public dsc c = new dsc();

    public fp6(wjc wjcVar) {
        this.b = wjcVar;
    }

    public static urc x(dsc dscVar) {
        return dscVar.texts.isEmpty() ? new isc() : dscVar.texts.size() == 1 ? dscVar.texts.get(0) : dscVar;
    }

    @Override // mzg
    public final void a(em0 em0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(em0Var);
        } finally {
            this.a--;
        }
    }

    @Override // mzg
    public final void b(o21 o21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(o21Var);
        } finally {
            this.a--;
        }
    }

    @Override // mzg
    public final void c(fk2 fk2Var) {
        jsc jscVar = new jsc();
        jscVar.text = ip6.l(fk2Var.h);
        w(jscVar);
    }

    @Override // mzg
    public final void d(o53 o53Var) {
        if (o53Var instanceof rfb) {
            usc uscVar = new usc();
            uscVar.text = y(o53Var);
            w(uscVar);
        } else if (o53Var instanceof py5) {
            w(ip6.h(((py5) o53Var).g));
        } else {
            v(o53Var);
        }
    }

    @Override // mzg
    public final void e(x34 x34Var) {
        msc mscVar = new msc();
        mscVar.text = y(x34Var);
        w(mscVar);
    }

    @Override // mzg
    public final void i(mp5 mp5Var) {
        w(y(mp5Var));
    }

    @Override // mzg
    public final void k(na6 na6Var) {
        if (!(na6Var instanceof my5)) {
            v(na6Var);
            return;
        }
        if (!this.c.texts.isEmpty()) {
            w(ip6.l("\n"));
        }
        w(ip6.h(((my5) na6Var).g));
        w(ip6.l("\n"));
    }

    @Override // mzg
    public final void l(ua6 ua6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(ua6Var);
        } finally {
            this.a--;
        }
    }

    @Override // mzg
    public final void m(f08 f08Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(f08Var);
        } finally {
            this.a--;
        }
    }

    @Override // mzg
    public final void n(d48 d48Var) {
        if (!this.c.texts.isEmpty()) {
            w(ip6.l("\n\n"));
        }
        v(d48Var);
    }

    @Override // mzg
    public final void o(pre preVar) {
        w(ip6.l(preVar.g));
    }

    @Override // mzg
    public final void q(fk2 fk2Var) {
        w(ip6.l(fk2Var.h));
    }

    @Override // mzg
    public final void r(x34 x34Var) {
        w(ip6.l("\n"));
    }

    @Override // mzg
    public final void s(mp5 mp5Var) {
        String str = mp5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            urc hscVar = new hsc();
            hscVar.text = y(mp5Var);
            hscVar.email = trim.substring(7);
            w(hscVar);
            return;
        }
        if (trim.startsWith("tel:")) {
            rsc rscVar = new rsc();
            rscVar.text = y(mp5Var);
            rscVar.phone = trim.substring(4);
            w(rscVar);
            return;
        }
        urc zscVar = new zsc();
        zscVar.text = y(mp5Var);
        zscVar.url = trim;
        w(zscVar);
    }

    @Override // mzg
    public final void t(x34 x34Var) {
        w(ip6.l(this.b instanceof dkc ? "\n" : " "));
    }

    @Override // mzg
    public final void u(x34 x34Var) {
        asc ascVar = new asc();
        ascVar.text = y(x34Var);
        w(ascVar);
    }

    public final void w(urc urcVar) {
        this.c.texts.add(urcVar);
    }

    public final urc y(an6 an6Var) {
        dsc dscVar = this.c;
        this.c = new dsc();
        v(an6Var);
        urc x = x(this.c);
        this.c = dscVar;
        return x;
    }
}
