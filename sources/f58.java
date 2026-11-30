// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f58 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ap7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ f58(ap7 ap7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ap7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                ((g68) ap7Var).G0((boolean[]) obj4, this.b, this.c, (c58) obj3, (nwa) obj, (m01) obj2);
                break;
            default:
                kxa kxaVar = (kxa) ap7Var;
                ex4 ex4Var = (ex4) obj3;
                ((m01) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    wva wvaVar = kxaVar.M2;
                    if (wvaVar != null) {
                        wvaVar.a(this.b, this.c, ex4Var != null);
                    }
                    if (ex4Var != null) {
                        gl.d3(new xw4(ex4Var, (byte) 3));
                        kxaVar.O0 = true;
                    }
                    kxaVar.dismiss();
                    break;
                }
                break;
        }
    }
}
