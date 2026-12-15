// default package

import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tod implements n64 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public tod(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 2:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
        }
    }

    @Override // n64
    public final /* bridge */ /* synthetic */ n64 a(Class cls, iz7 iz7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, iz7Var);
                hashMap.remove(cls);
                break;
            case 1:
                hashMap2.put(cls, iz7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, iz7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }
}
