// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q78 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ jr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ q78(jr7 jr7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = jr7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        jr7 jr7Var = this.d;
        switch (b) {
            case 0:
                ((q88) jr7Var).G0((boolean[]) obj4, this.b, this.c, (n78) obj3, (zya) obj, (x01) obj2);
                break;
            default:
                wza wzaVar = (wza) jr7Var;
                wy4 wy4Var = (wy4) obj3;
                ((x01) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    iya iyaVar = wzaVar.I2;
                    if (iyaVar != null) {
                        iyaVar.a(this.b, this.c, wy4Var != null);
                    }
                    if (wy4Var != null) {
                        gl.d3(new py4(wy4Var, (byte) 3));
                        wzaVar.M0 = true;
                    }
                    wzaVar.dismiss();
                    break;
                }
                break;
        }
    }
}
