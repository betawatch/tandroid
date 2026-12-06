// default package

import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bmd implements u54 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public bmd(byte b) {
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

    @Override // u54
    public final /* bridge */ /* synthetic */ u54 a(Class cls, nx7 nx7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, nx7Var);
                hashMap.remove(cls);
                break;
            case 1:
                hashMap2.put(cls, nx7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, nx7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }
}
