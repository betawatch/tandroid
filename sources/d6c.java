// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum d6c extends c7c {
    public d6c() {
        super("CommentEnd", 48);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        b4c b4cVar = m4cVar.n;
        char d = ul1Var.d();
        b6c b6cVar = c7c.k0;
        if (d == 0) {
            m4cVar.m(this);
            StringBuilder sb = b4cVar.e;
            sb.append("--");
            sb.append((char) 65533);
            m4cVar.c = b6cVar;
            return;
        }
        if (d == '!') {
            m4cVar.m(this);
            m4cVar.c = c7c.n0;
            return;
        }
        if (d == '-') {
            m4cVar.m(this);
            b4cVar.e.append('-');
            return;
        }
        x4c x4cVar = c7c.a;
        if (d == '>') {
            m4cVar.i();
            m4cVar.c = x4cVar;
        } else if (d == 65535) {
            m4cVar.l(this);
            m4cVar.i();
            m4cVar.c = x4cVar;
        } else {
            m4cVar.m(this);
            StringBuilder sb2 = b4cVar.e;
            sb2.append("--");
            sb2.append(d);
            m4cVar.c = b6cVar;
        }
    }
}
