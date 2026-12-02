// default package

import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hkd implements p54 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public hkd(byte b) {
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
    public final /* bridge */ /* synthetic */ p54 a(Class cls, xv7 xv7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, xv7Var);
                hashMap.remove(cls);
                break;
            case 1:
                hashMap2.put(cls, xv7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, xv7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }
}
