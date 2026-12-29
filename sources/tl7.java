// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class tl7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ tl7(cn7 cn7Var, long j, boolean z, g8c g8cVar, long j2) {
        this.e = cn7Var;
        this.b = j;
        this.d = z;
        this.f = g8cVar;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        clc clcVar;
        byte b = this.a;
        TLObject tLObject = this.f;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((cn7) obj).getMessagesController().P3(this.b, this.d, (g8c) tLObject, this.c);
                break;
            default:
                h7b h7bVar = (h7b) obj;
                int i = h7bVar.a;
                if (mob.d(psb.b, tLObject)) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        l2d c2 = mk7.w1(i).c2(j2);
                        if (c2 != null && (clcVar = c2.settings) != null) {
                            clcVar.flags &= -16385;
                            clcVar.charge_paid_message_stars = 0L;
                        }
                        mk7.w1(i).c4.edit().putLong(zt6.n(j2, "dialog_bar_paying_"), 0L).apply();
                        mk7.w1(i).l3(mk7.w1(i).b2(Long.valueOf(j2)), mk7.w1(i).O0(Long.valueOf(-j2)), true);
                        jx2.r(i).D(true);
                        ex7.f(i).k(ex7.U3, Long.valueOf(j2));
                        break;
                    } else {
                        h7bVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ tl7(h7b h7bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = h7bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
