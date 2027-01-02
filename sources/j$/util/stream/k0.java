package j$.util.stream;

import j$.util.Optional;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class k0 extends l0 {
    public static final g0 c;
    public static final g0 d;

    static {
        f7 f7Var = f7.REFERENCE;
        c = new g0(true, f7Var, Optional.empty(), new q((byte) 16), new q((byte) 17));
        d = new g0(false, f7Var, Optional.empty(), new q((byte) 16), new q((byte) 17));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.a) {
            return Optional.of(this.b);
        }
        return null;
    }
}
