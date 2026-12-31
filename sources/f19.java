// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class f19 implements j37 {
    public final r73 a;
    public final s09 b;
    public final oh2 c;
    public final rfi d;
    public final int e;

    public f19(r73 r73Var, fc3 fc3Var) {
        s09 s09Var = new s09((Object) fc3Var, (byte) 1);
        oh2 oh2Var = new oh2((byte) 8);
        rfi rfiVar = new rfi();
        this.a = r73Var;
        this.b = s09Var;
        this.c = oh2Var;
        this.d = rfiVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // j37
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final g19 d(ww6 ww6Var) {
        ww6Var.b.getClass();
        return new g19(ww6Var, this.a, this.b, this.c.s(ww6Var), this.d, this.e, null);
    }

    @Override // j37
    public final j37 a() {
        return this;
    }

    @Override // j37
    public final j37 b() {
        return this;
    }

    @Override // j37
    public final j37 c(jri jriVar) {
        return this;
    }
}
