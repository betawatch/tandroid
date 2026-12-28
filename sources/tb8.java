// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb8 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ uv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tb8(uv7 uv7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = uv7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        uv7 uv7Var = this.d;
        switch (b) {
            case 0:
                ((uc8) uv7Var).P0((boolean[]) obj4, this.b, this.c, (qb8) obj3, (f2b) obj, (d21) obj2);
                break;
            default:
                c3b c3bVar = (c3b) uv7Var;
                f35 f35Var = (f35) obj3;
                ((d21) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    n1b n1bVar = c3bVar.O2;
                    if (n1bVar != null) {
                        n1bVar.a(this.b, this.c, f35Var != null);
                    }
                    if (f35Var != null) {
                        nm.h3(new x25(f35Var, (byte) 3));
                        c3bVar.P0 = true;
                    }
                    c3bVar.dismiss();
                    break;
                }
                break;
        }
    }
}
