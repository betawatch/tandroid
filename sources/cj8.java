// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj8 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ r28 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cj8(r28 r28Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = r28Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        r28 r28Var = this.d;
        switch (b) {
            case 0:
                ((ck8) r28Var).P0((boolean[]) obj4, this.b, this.c, (zi8) obj3, (qcb) obj, (j31) obj2);
                break;
            default:
                ndb ndbVar = (ndb) r28Var;
                j75 j75Var = (j75) obj3;
                ((j31) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    ybb ybbVar = ndbVar.O2;
                    if (ybbVar != null) {
                        ybbVar.a(this.b, this.c, j75Var != null);
                    }
                    if (j75Var != null) {
                        cn.g3(new b75(j75Var, (byte) 3));
                        ndbVar.P0 = true;
                    }
                    ndbVar.dismiss();
                    break;
                }
                break;
        }
    }
}
