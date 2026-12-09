// default package

import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class umd implements y54 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public umd(byte b) {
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

    @Override // y54
    public final /* bridge */ /* synthetic */ y54 a(Class cls, sy7 sy7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, sy7Var);
                hashMap.remove(cls);
                break;
            case 1:
                hashMap2.put(cls, sy7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, sy7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }
}
