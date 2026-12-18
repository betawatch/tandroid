// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c9b implements yvc {
    public final /* synthetic */ pcb a;
    public final /* synthetic */ e65 b;
    public final /* synthetic */ kk c;
    public final /* synthetic */ TL_stars.TL_starGiftUnique d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TLRPC.TL_textWithEntities f;
    public final /* synthetic */ boolean g;

    public /* synthetic */ c9b(pcb pcbVar, e65 e65Var, kk kkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = pcbVar;
        this.b = e65Var;
        this.c = kkVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override // yvc
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final pcb pcbVar = this.a;
        pcbVar.e2.setLoading(false);
        final e65 e65Var = this.b;
        if (e65Var != null) {
            e65Var.y0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        sbb sbbVar = new sbb(this.c, tL_payments_paymentFormStarGift);
        Context context = pcbVar.getContext();
        f6c f6cVar = pcbVar.K0;
        int i = pcbVar.a;
        String p1 = pcbVar.p1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        ubb ubbVar = new ubb(context, f6cVar, tL_starGiftUnique, sbbVar, i, j, p1, false, new rvc() { // from class: s9b
            @Override // rvc
            public final void a(Object obj2, Object obj3) {
                sbb sbbVar2 = (sbb) obj2;
                k21 k21Var = (k21) obj3;
                k21Var.d();
                pcb pcbVar2 = pcb.this;
                afb u = afb.u(pcbVar2.a, sbbVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = sbbVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new ri8(pcbVar2, k21Var, tL_starGiftUnique2, j2, e65Var, (byte) 1));
            }
        });
        ubbVar.p = tL_textWithEntities;
        ubbVar.q = z;
        if (j88.g(pcbVar.a, tL_starGiftUnique, j)) {
            ubbVar.k = new ru0(pcbVar, tL_starGiftUnique, j, tL_textWithEntities, z, e65Var, (byte) 7);
        }
        ubbVar.b();
    }
}
