// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class bvd implements kv2, c6g {
    public final /* synthetic */ byte a;

    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 0:
                return new ivd();
            default:
                return new fo2((byte) 0);
        }
    }
}
