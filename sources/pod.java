// default package

import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pod implements m64 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public pod(byte b) {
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

    @Override // m64
    public final /* bridge */ /* synthetic */ m64 a(Class cls, fz7 fz7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, fz7Var);
                hashMap.remove(cls);
                break;
            case 1:
                hashMap2.put(cls, fz7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, fz7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }
}
