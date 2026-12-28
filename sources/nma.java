// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nma extends so3 {
    public final /* synthetic */ oma n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nma(oma omaVar, Context context, int i, wie wieVar) {
        super(i, wieVar, context, true, true);
        this.n = omaVar;
    }

    @Override // so3, of9
    public final void t(kg9 kg9Var, int i) {
        tub tubVar;
        sm5 sm5Var = (sm5) kg9Var.a;
        rma rmaVar = this.n.O;
        qzc qzcVar = null;
        if (rmaVar.b2 || rmaVar.c2) {
            int i2 = aje.Wg;
            int i3 = aje.Og;
            cke.X(sm5Var.b, i2, null);
            sm5Var.L = i3;
            sm5Var.w.b(aje.v5, i3, aje.w5);
        }
        tsc tscVar = (tsc) sy6.e0(rmaVar.a).m1.get(i);
        cic cicVar = tscVar.peer;
        long j = cicVar.user_id;
        if (j != 0) {
            qzcVar = gj7.w1(rmaVar.a).b2(Long.valueOf(tscVar.peer.user_id));
            tubVar = null;
        } else {
            long j2 = cicVar.channel_id;
            if (j2 != 0) {
                j = -j2;
                tubVar = gj7.w1(rmaVar.a).O0(Long.valueOf(tscVar.peer.channel_id));
            } else {
                long j3 = cicVar.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    tubVar = gj7.w1(rmaVar.a).O0(Long.valueOf(tscVar.peer.chat_id));
                } else {
                    tubVar = null;
                    j = 0;
                }
            }
        }
        boolean z = j == sm5Var.getDialogId();
        sm5Var.setTag(Long.valueOf(j));
        sm5Var.a(j, true, qzcVar != null ? n6f.k(qzcVar, true) : tubVar != null ? tubVar.title : "");
        boolean z2 = rmaVar.O1.h(j) >= 0;
        if (sm5Var.x) {
            sm5Var.w.a(z2, z);
        }
    }
}
