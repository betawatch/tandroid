// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n68 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ hq7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ n68(hq7 hq7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = hq7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        hq7 hq7Var = this.d;
        switch (b) {
            case 0:
                ((n78) hq7Var).G0((boolean[]) obj4, this.b, this.c, (k68) obj3, (vxa) obj, (m01) obj2);
                break;
            default:
                sya syaVar = (sya) hq7Var;
                zx4 zx4Var = (zx4) obj3;
                ((m01) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    exa exaVar = syaVar.M2;
                    if (exaVar != null) {
                        exaVar.b(this.b, this.c, zx4Var != null);
                    }
                    if (zx4Var != null) {
                        hl.d3(new sx4(zx4Var, (byte) 3));
                        syaVar.O0 = true;
                    }
                    syaVar.dismiss();
                    break;
                }
                break;
        }
    }
}
