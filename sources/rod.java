// default package

import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rod implements n64 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public rod(byte b) {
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
    public final /* bridge */ /* synthetic */ n64 a(Class cls, gz7 gz7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, gz7Var);
                hashMap.remove(cls);
                break;
            case 1:
                hashMap2.put(cls, gz7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, gz7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }
}
