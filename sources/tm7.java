// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tm7 extends s3 {
    public final s3 e;
    public final q56 f;

    public tm7(s3 s3Var, q56 q56Var) {
        s3Var.getClass();
        this.e = s3Var;
        this.f = q56Var;
    }

    @Override // s3
    public final void b() {
        this.e.b();
    }

    @Override // s3
    public final Map d() {
        return new yo6(this.e.a(), new q56(this, (byte) 23));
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
        return new fy5(this.e.g().iterator(), new ot4(this.f, (byte) 1));
    }

    @Override // s3
    public final Collection i(Object obj) {
        return w2i.b((List) this.e.i(obj), new sm7(this, obj));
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
