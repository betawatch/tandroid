// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd8 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ax7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nd8(ax7 ax7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ax7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        ax7 ax7Var = this.d;
        switch (b) {
            case 0:
                ((ne8) ax7Var).P0((boolean[]) obj4, this.b, this.c, (kd8) obj3, (y3b) obj, (e21) obj2);
                break;
            default:
                v4b v4bVar = (v4b) ax7Var;
                g35 g35Var = (g35) obj3;
                ((e21) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    g3b g3bVar = v4bVar.O2;
                    if (g3bVar != null) {
                        g3bVar.a(this.b, this.c, g35Var != null);
                    }
                    if (g35Var != null) {
                        nm.h3(new y25(g35Var, (byte) 3));
                        v4bVar.P0 = true;
                    }
                    v4bVar.dismiss();
                    break;
                }
                break;
        }
    }
}
