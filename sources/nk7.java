// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class nk7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ nk7(xl7 xl7Var, long j, boolean z, p5c p5cVar, long j2) {
        this.e = xl7Var;
        this.b = j;
        this.d = z;
        this.f = p5cVar;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kic kicVar;
        byte b = this.a;
        TLObject tLObject = this.f;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((xl7) obj).getMessagesController().R3(this.b, this.d, (p5c) tLObject, this.c);
                break;
            default:
                o5b o5bVar = (o5b) obj;
                int i = o5bVar.a;
                if (emb.d(hqb.b, tLObject)) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        rzc c2 = gj7.w1(i).c2(j2);
                        if (c2 != null && (kicVar = c2.settings) != null) {
                            kicVar.flags &= -16385;
                            kicVar.charge_paid_message_stars = 0L;
                        }
                        gj7.w1(i).c4.edit().putLong(ss6.n(j2, "dialog_bar_paying_"), 0L).apply();
                        gj7.w1(i).n3(gj7.w1(i).b2(Long.valueOf(j2)), gj7.w1(i).O0(Long.valueOf(-j2)), true);
                        hx2.r(i).D(true);
                        yv7.f(i).k(yv7.U3, Long.valueOf(j2));
                        break;
                    } else {
                        o5bVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ nk7(o5b o5bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = o5bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
