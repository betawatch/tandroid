// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ek7 extends s3 {
    public final s3 e;
    public final l36 f;

    public ek7(s3 s3Var, l36 l36Var) {
        s3Var.getClass();
        this.e = s3Var;
        this.f = l36Var;
    }

    @Override // s3
    public final void b() {
        this.e.b();
    }

    @Override // s3
    public final Map d() {
        return new sm6(this.e.a(), new l36(this, (byte) 23));
    }

    @Override // s3
    public final Collection e() {
        return new r3(this, (byte) 0);
    }

    @Override // s3
    public final Set f() {
        return this.e.j();
    }

    @Override // s3
    public final Iterator h() {
        return new cw5(this.e.g().iterator(), new ur4(this.f, (byte) 1));
    }

    @Override // s3
    public final Collection i(Object obj) {
        return z2i.b((List) this.e.i(obj), new dk7(this, obj));
    }

    @Override // s3
    public final boolean k(Object obj, Object obj2) {
        return i(obj).remove(obj2);
    }

    @Override // s3
    public final int l() {
        return this.e.l();
    }
}
