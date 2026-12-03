// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g88 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ zr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g88(zr7 zr7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = zr7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        zr7 zr7Var = this.d;
        switch (b) {
            case 0:
                ((g98) zr7Var).H0((boolean[]) obj4, this.b, this.c, (d88) obj3, (sza) obj, (j11) obj2);
                break;
            default:
                p0b p0bVar = (p0b) zr7Var;
                pz4 pz4Var = (pz4) obj3;
                ((j11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    bza bzaVar = p0bVar.I2;
                    if (bzaVar != null) {
                        bzaVar.b(this.b, this.c, pz4Var != null);
                    }
                    if (pz4Var != null) {
                        ol.d3(new iz4(pz4Var, (byte) 3));
                        p0bVar.M0 = true;
                    }
                    p0bVar.dismiss();
                    break;
                }
                break;
        }
    }
}
