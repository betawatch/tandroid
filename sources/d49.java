// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class d49 implements a57 {
    public final m93 a;
    public final e68 b;
    public final x27 c;
    public final wff d;
    public final int e;

    public d49(m93 m93Var, ld3 ld3Var) {
        e68 e68Var = new e68(ld3Var, (byte) 22);
        x27 x27Var = new x27();
        wff wffVar = new wff((byte) 17);
        this.a = m93Var;
        this.b = e68Var;
        this.c = x27Var;
        this.d = wffVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // a57
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final e49 d(my6 my6Var) {
        my6Var.b.getClass();
        return new e49(my6Var, this.a, this.b, this.c.H(my6Var), this.d, this.e, null);
    }

    @Override // a57
    public final a57 a() {
        return this;
    }

    @Override // a57
    public final a57 b() {
        return this;
    }

    @Override // a57
    public final a57 c(rrf rrfVar) {
        return this;
    }
}
