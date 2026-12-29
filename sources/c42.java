// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c42 implements h42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k2d b;

    public /* synthetic */ c42(k2d k2dVar, byte b) {
        this.a = b;
        this.b = k2dVar;
    }

    @Override // h42
    public final String run() {
        kh8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        k2d k2dVar = this.b;
        switch (b) {
            case 0:
                g = kh8.g();
                sb = new StringBuilder("+");
                str = k2dVar.phone;
                break;
            default:
                g = kh8.g();
                sb = new StringBuilder("+");
                str = k2dVar.phone;
                break;
        }
        return mob.l(sb, str, g);
    }
}
