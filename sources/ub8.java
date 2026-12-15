// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ub8 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ kv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ub8(kv7 kv7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = kv7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        kv7 kv7Var = this.d;
        switch (b) {
            case 0:
                ((uc8) kv7Var).I0((boolean[]) obj4, this.b, this.c, (rb8) obj3, (r3b) obj, (u11) obj2);
                break;
            default:
                p4b p4bVar = (p4b) kv7Var;
                y15 y15Var = (y15) obj3;
                ((u11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    z2b z2bVar = p4bVar.L2;
                    if (z2bVar != null) {
                        z2bVar.a(this.b, this.c, y15Var != null);
                    }
                    if (y15Var != null) {
                        bm.f3(new r15(y15Var, (byte) 3));
                        p4bVar.M0 = true;
                    }
                    p4bVar.dismiss();
                    break;
                }
                break;
        }
    }
}
