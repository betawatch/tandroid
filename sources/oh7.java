// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class oh7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ oh7(wi7 wi7Var, long j, boolean z, h4c h4cVar, long j2) {
        this.e = wi7Var;
        this.b = j;
        this.d = z;
        this.f = h4cVar;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nnc nncVar;
        byte b = this.a;
        TLObject tLObject = this.f;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((wi7) obj).getMessagesController().P3(this.b, this.d, (h4c) tLObject, this.c);
                break;
            default:
                l0b l0bVar = (l0b) obj;
                int i = l0bVar.a;
                if (loa.d(flb.b, tLObject)) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        t8d c2 = gg7.w1(i).c2(j2);
                        if (c2 != null && (nncVar = c2.settings) != null) {
                            nncVar.flags &= -16385;
                            nncVar.charge_paid_message_stars = 0L;
                        }
                        gg7.w1(i).c4.edit().putLong(zo6.n(j2, "dialog_bar_paying_"), 0L).apply();
                        gg7.w1(i).l3(gg7.w1(i).b2(Long.valueOf(j2)), gg7.w1(i).O0(Long.valueOf(-j2)), true);
                        uv2.r(i).D(true);
                        ws7.f(i).k(ws7.U3, Long.valueOf(j2));
                        break;
                    } else {
                        l0bVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ oh7(l0b l0bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = l0bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
