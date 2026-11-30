// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class fhb extends da3 implements ygb {
    public ygb a;
    public long b;

    @Override // ygb
    public final int b(long j) {
        ygb ygbVar = this.a;
        ygbVar.getClass();
        return ygbVar.b(j - this.b);
    }

    @Override // da3, x01
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // ygb
    public final long i(int i) {
        ygb ygbVar = this.a;
        ygbVar.getClass();
        return ygbVar.i(i) + this.b;
    }

    @Override // ygb
    public final List l(long j) {
        ygb ygbVar = this.a;
        ygbVar.getClass();
        return ygbVar.l(j - this.b);
    }

    @Override // ygb
    public final int q() {
        ygb ygbVar = this.a;
        ygbVar.getClass();
        return ygbVar.q();
    }
}
