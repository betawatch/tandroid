// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum v0c extends x1c {
    public v0c() {
        super("CommentStartDash", 45);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        xyb xybVar = hzbVar.n;
        char d = wk1Var.d();
        w0c w0cVar = x1c.k0;
        if (d == 0) {
            hzbVar.m(this);
            xybVar.e.append((char) 65533);
            hzbVar.c = w0cVar;
            return;
        }
        if (d == '-') {
            hzbVar.c = x1c.j0;
            return;
        }
        szb szbVar = x1c.a;
        if (d == '>') {
            hzbVar.m(this);
            hzbVar.i();
            hzbVar.c = szbVar;
        } else if (d != 65535) {
            xybVar.e.append(d);
            hzbVar.c = w0cVar;
        } else {
            hzbVar.l(this);
            hzbVar.i();
            hzbVar.c = szbVar;
        }
    }
}
