// default package

import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gkd implements p54 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public gkd(byte b) {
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

    @Override // p54
    public final /* bridge */ /* synthetic */ p54 a(Class cls, wv7 wv7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, wv7Var);
                hashMap.remove(cls);
                break;
            case 1:
                hashMap2.put(cls, wv7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, wv7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }
}
