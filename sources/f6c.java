// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum f6c extends e7c {
    public f6c() {
        super("CommentEnd", 48);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        d4c d4cVar = o4cVar.n;
        char d = ul1Var.d();
        d6c d6cVar = e7c.k0;
        if (d == 0) {
            o4cVar.m(this);
            StringBuilder sb = d4cVar.e;
            sb.append("--");
            sb.append((char) 65533);
            o4cVar.c = d6cVar;
            return;
        }
        if (d == '!') {
            o4cVar.m(this);
            o4cVar.c = e7c.n0;
            return;
        }
        if (d == '-') {
            o4cVar.m(this);
            d4cVar.e.append('-');
            return;
        }
        z4c z4cVar = e7c.a;
        if (d == '>') {
            o4cVar.i();
            o4cVar.c = z4cVar;
        } else if (d == 65535) {
            o4cVar.l(this);
            o4cVar.i();
            o4cVar.c = z4cVar;
        } else {
            o4cVar.m(this);
            StringBuilder sb2 = d4cVar.e;
            sb2.append("--");
            sb2.append(d);
            o4cVar.c = d6cVar;
        }
    }
}
