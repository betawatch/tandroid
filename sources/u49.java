// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u49 implements z57 {
    public final f93 a;
    public final e58 b;
    public final bl2 c;
    public final k4i d;
    public final int e;

    public u49(f93 f93Var, td3 td3Var) {
        e58 e58Var = new e58(td3Var, (byte) 25);
        bl2 bl2Var = new bl2((byte) 6);
        k4i k4iVar = new k4i((byte) 18);
        this.a = f93Var;
        this.b = e58Var;
        this.c = bl2Var;
        this.d = k4iVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // z57
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final v49 d(nz6 nz6Var) {
        nz6Var.b.getClass();
        return new v49(nz6Var, this.a, this.b, this.c.s(nz6Var), this.d, this.e, null);
    }

    @Override // z57
    public final z57 a() {
        return this;
    }

    @Override // z57
    public final z57 b() {
        return this;
    }

    @Override // z57
    public final z57 c(egi egiVar) {
        return this;
    }
}
