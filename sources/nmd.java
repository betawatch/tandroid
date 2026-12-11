// default package

import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nmd implements w54 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public nmd(byte b) {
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

    @Override // w54
    public final /* bridge */ /* synthetic */ w54 a(Class cls, fy7 fy7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, fy7Var);
                hashMap.remove(cls);
                break;
            case 1:
                hashMap2.put(cls, fy7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, fy7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }
}
