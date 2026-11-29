// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p58 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ kp7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ p58(kp7 kp7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = kp7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                ((p68) kp7Var).H0((boolean[]) obj4, this.b, this.c, (m58) obj3, (vwa) obj, (l11) obj2);
                break;
            default:
                sxa sxaVar = (sxa) kp7Var;
                ay4 ay4Var = (ay4) obj3;
                ((l11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    dwa dwaVar = sxaVar.M2;
                    if (dwaVar != null) {
                        dwaVar.a(this.b, this.c, ay4Var != null);
                    }
                    if (ay4Var != null) {
                        hm.c3(new sx4(ay4Var, (byte) 3));
                        sxaVar.O0 = true;
                    }
                    sxaVar.dismiss();
                    break;
                }
                break;
        }
    }
}
