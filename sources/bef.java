// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class bef implements dv2, dph {
    public final /* synthetic */ byte a;

    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        switch (this.a) {
            case 0:
                return new jef();
            default:
                return new yn2((byte) 0);
        }
    }
}
