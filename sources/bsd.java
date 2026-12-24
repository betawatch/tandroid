// default package

import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class bsd implements l64 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public bsd(byte b) {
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

    @Override // l64
    public final /* bridge */ /* synthetic */ l64 a(Class cls, m08 m08Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, m08Var);
                hashMap.remove(cls);
                break;
            case 1:
                hashMap2.put(cls, m08Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, m08Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }
}
