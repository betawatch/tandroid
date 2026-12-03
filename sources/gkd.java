// default package

import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class gkd implements q54 {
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

    @Override // q54
    public final /* bridge */ /* synthetic */ q54 a(Class cls, xv7 xv7Var) {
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
