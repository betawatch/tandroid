// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum l6c extends a7c {
    public l6c() {
        super("DoctypePublicIdentifier_singleQuoted", 57);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        a4c a4cVar = k4cVar.m;
        char d = ul1Var.d();
        if (d == 0) {
            k4cVar.m(this);
            a4cVar.f.append((char) 65533);
            return;
        }
        if (d == '\'') {
            k4cVar.c = a7c.w0;
            return;
        }
        v4c v4cVar = a7c.a;
        if (d == '>') {
            k4cVar.m(this);
            k4cVar.j();
            k4cVar.c = v4cVar;
        } else {
            if (d != 65535) {
                a4cVar.f.append(d);
                return;
            }
            k4cVar.l(this);
            k4cVar.j();
            k4cVar.c = v4cVar;
        }
    }
}
