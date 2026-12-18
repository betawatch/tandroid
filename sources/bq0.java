// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq0 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq0 b;

    public /* synthetic */ bq0(kq0 kq0Var, byte b) {
        this.a = b;
        this.b = kq0Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        kq0 kq0Var = this.b;
        switch (b) {
            case 0:
                kq0Var.Y = (cj1) obj;
                break;
            default:
                cm.f3(new n40(kq0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 16));
                break;
        }
    }
}
