// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bb8 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ zu7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bb8(zu7 zu7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = zu7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        zu7 zu7Var = this.d;
        switch (b) {
            case 0:
                ((bc8) zu7Var).H0((boolean[]) obj4, this.b, this.c, (ya8) obj3, (k2b) obj, (u11) obj2);
                break;
            default:
                h3b h3bVar = (h3b) zu7Var;
                j15 j15Var = (j15) obj3;
                ((u11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    t1b t1bVar = h3bVar.I2;
                    if (t1bVar != null) {
                        t1bVar.a(this.b, this.c, j15Var != null);
                    }
                    if (j15Var != null) {
                        bm.f3(new c15(j15Var, (byte) 3));
                        h3bVar.M0 = true;
                    }
                    h3bVar.dismiss();
                    break;
                }
                break;
        }
    }
}
