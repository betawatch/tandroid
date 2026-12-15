// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum k6c extends e7c {
    public k6c() {
        super("DoctypeName", 52);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        e4c e4cVar = o4cVar.m;
        if (ul1Var.o()) {
            e4cVar.e.append(ul1Var.e());
            return;
        }
        char d = ul1Var.d();
        if (d == 0) {
            o4cVar.m(this);
            e4cVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            z4c z4cVar = e7c.a;
            if (d == '>') {
                o4cVar.j();
                o4cVar.c = z4cVar;
                return;
            } else if (d == 65535) {
                o4cVar.l(this);
                o4cVar.j();
                o4cVar.c = z4cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                e4cVar.e.append(d);
                return;
            }
        }
        o4cVar.c = e7c.r0;
    }
}
