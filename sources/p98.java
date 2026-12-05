// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p98 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ nt7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ p98(nt7 nt7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = nt7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        nt7 nt7Var = this.d;
        switch (b) {
            case 0:
                ((pa8) nt7Var).H0((boolean[]) obj4, this.b, this.c, (m98) obj3, (g1b) obj, (k11) obj2);
                break;
            default:
                d2b d2bVar = (d2b) nt7Var;
                zz4 zz4Var = (zz4) obj3;
                ((k11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    p0b p0bVar = d2bVar.I2;
                    if (p0bVar != null) {
                        p0bVar.b(this.b, this.c, zz4Var != null);
                    }
                    if (zz4Var != null) {
                        pl.e3(new sz4(zz4Var, (byte) 3));
                        d2bVar.M0 = true;
                    }
                    d2bVar.dismiss();
                    break;
                }
                break;
        }
    }
}
