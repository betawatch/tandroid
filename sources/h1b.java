// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h1b implements xmc {
    public final /* synthetic */ s4b a;
    public final /* synthetic */ a25 b;
    public final /* synthetic */ jk c;
    public final /* synthetic */ TL_stars.TL_starGiftUnique d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TLRPC.TL_textWithEntities f;
    public final /* synthetic */ boolean g;

    public /* synthetic */ h1b(s4b s4bVar, a25 a25Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = s4bVar;
        this.b = a25Var;
        this.c = jkVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override // xmc
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final s4b s4bVar = this.a;
        s4bVar.b2.setLoading(false);
        final a25 a25Var = this.b;
        if (a25Var != null) {
            a25Var.z0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        u3b u3bVar = new u3b(this.c, tL_payments_paymentFormStarGift);
        Context context = s4bVar.getContext();
        yxb yxbVar = s4bVar.H0;
        int i = s4bVar.a;
        String o1 = s4bVar.o1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        w3b w3bVar = new w3b(context, yxbVar, tL_starGiftUnique, u3bVar, i, j, o1, false, new qmc() { // from class: u1b
            @Override // qmc
            public final void a(Object obj2, Object obj3) {
                u3b u3bVar2 = (u3b) obj2;
                u11 u11Var = (u11) obj3;
                u11Var.d();
                s4b s4bVar2 = s4b.this;
                d7b u = d7b.u(s4bVar2.a, u3bVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = u3bVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new xb8(s4bVar2, u11Var, tL_starGiftUnique2, j2, a25Var, (byte) 1));
            }
        });
        w3bVar.p = tL_textWithEntities;
        w3bVar.q = z;
        if (v18.g(s4bVar.a, tL_starGiftUnique, j)) {
            w3bVar.k = new du0(s4bVar, tL_starGiftUnique, j, tL_textWithEntities, z, a25Var, (byte) 7);
        }
        w3bVar.b();
    }
}
