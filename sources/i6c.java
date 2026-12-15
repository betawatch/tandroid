// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum i6c extends c7c {
    public i6c() {
        super("DoctypeName", 52);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        c4c c4cVar = m4cVar.m;
        if (ul1Var.o()) {
            c4cVar.e.append(ul1Var.e());
            return;
        }
        char d = ul1Var.d();
        if (d == 0) {
            m4cVar.m(this);
            c4cVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            x4c x4cVar = c7c.a;
            if (d == '>') {
                m4cVar.j();
                m4cVar.c = x4cVar;
                return;
            } else if (d == 65535) {
                m4cVar.l(this);
                m4cVar.j();
                m4cVar.c = x4cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                c4cVar.e.append(d);
                return;
            }
        }
        m4cVar.c = c7c.r0;
    }
}
