// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ebg implements s64 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public ebg(byte b) {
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

    @Override // s64
    public final /* bridge */ /* synthetic */ s64 a(Class cls, mz7 mz7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, mz7Var);
                hashMap.remove(cls);
                break;
            case 1:
                hashMap2.put(cls, mz7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, mz7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }
}
