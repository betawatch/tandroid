// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r78 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ kr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ r78(kr7 kr7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = kr7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        kr7 kr7Var = this.d;
        switch (b) {
            case 0:
                ((r88) kr7Var).H0((boolean[]) obj4, this.b, this.c, (o78) obj3, (aza) obj, (x01) obj2);
                break;
            default:
                xza xzaVar = (xza) kr7Var;
                vy4 vy4Var = (vy4) obj3;
                ((x01) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    jya jyaVar = xzaVar.I2;
                    if (jyaVar != null) {
                        jyaVar.b(this.b, this.c, vy4Var != null);
                    }
                    if (vy4Var != null) {
                        gl.d3(new oy4(vy4Var, (byte) 3));
                        xzaVar.M0 = true;
                    }
                    xzaVar.dismiss();
                    break;
                }
                break;
        }
    }
}
