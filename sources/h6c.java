// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum h6c extends c7c {
    public h6c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        c4c c4cVar = m4cVar.m;
        boolean o = ul1Var.o();
        i6c i6cVar = c7c.q0;
        if (o) {
            c4cVar.s();
            m4cVar.c = i6cVar;
            return;
        }
        char d = ul1Var.d();
        if (d == 0) {
            m4cVar.m(this);
            c4cVar.s();
            c4cVar.e.append((char) 65533);
            m4cVar.c = i6cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                m4cVar.l(this);
                c4cVar.s();
                m4cVar.j();
                m4cVar.c = c7c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            c4cVar.s();
            c4cVar.e.append(d);
            m4cVar.c = i6cVar;
        }
    }
}
