// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum u5c extends t6c {
    public u5c() {
        super("CommentEnd", 48);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        s3c s3cVar = d4cVar.n;
        char d = ul1Var.d();
        s5c s5cVar = t6c.k0;
        if (d == 0) {
            d4cVar.m(this);
            StringBuilder sb = s3cVar.e;
            sb.append("--");
            sb.append((char) 65533);
            d4cVar.c = s5cVar;
            return;
        }
        if (d == '!') {
            d4cVar.m(this);
            d4cVar.c = t6c.n0;
            return;
        }
        if (d == '-') {
            d4cVar.m(this);
            s3cVar.e.append('-');
            return;
        }
        o4c o4cVar = t6c.a;
        if (d == '>') {
            d4cVar.i();
            d4cVar.c = o4cVar;
        } else if (d == 65535) {
            d4cVar.l(this);
            d4cVar.i();
            d4cVar.c = o4cVar;
        } else {
            d4cVar.m(this);
            StringBuilder sb2 = s3cVar.e;
            sb2.append("--");
            sb2.append(d);
            d4cVar.c = s5cVar;
        }
    }
}
