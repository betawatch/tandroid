// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class tmd implements wr2, hpf {
    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        return new tk2((byte) 0);
    }
}
