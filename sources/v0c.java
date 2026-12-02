// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
