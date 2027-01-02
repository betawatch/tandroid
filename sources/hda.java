// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hda extends wl3 {
    public final /* synthetic */ ida n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hda(ida idaVar, Context context, int i, ave aveVar) {
        super(i, aveVar, context, true, true);
        this.n = idaVar;
    }

    @Override // wl3, d89
    public final void t(z89 z89Var, int i) {
        jlb jlbVar;
        sh5 sh5Var = (sh5) z89Var.a;
        lda ldaVar = this.n.O;
        w8d w8dVar = null;
        if (ldaVar.b2 || ldaVar.c2) {
            int i2 = eve.Wg;
            int i3 = eve.Og;
            fwe.X(sh5Var.b, i2, null);
            sh5Var.L = i3;
            sh5Var.w.b(eve.v5, i3, eve.w5);
        }
        z1d z1dVar = (z1d) ut6.e0(ldaVar.a).m1.get(i);
        ylc ylcVar = z1dVar.peer;
        long j = ylcVar.user_id;
        if (j != 0) {
            w8dVar = rd7.w1(ldaVar.a).b2(Long.valueOf(z1dVar.peer.user_id));
            jlbVar = null;
        } else {
            long j2 = ylcVar.channel_id;
            if (j2 != 0) {
                j = -j2;
                jlbVar = rd7.w1(ldaVar.a).O0(Long.valueOf(z1dVar.peer.channel_id));
            } else {
                long j3 = ylcVar.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    jlbVar = rd7.w1(ldaVar.a).O0(Long.valueOf(z1dVar.peer.chat_id));
                } else {
                    jlbVar = null;
                    j = 0;
                }
            }
        }
        boolean z = j == sh5Var.getDialogId();
        sh5Var.setTag(Long.valueOf(j));
        sh5Var.a(j, true, w8dVar != null ? hif.k(w8dVar, true) : jlbVar != null ? jlbVar.title : "");
        boolean z2 = ldaVar.O1.h(j) >= 0;
        if (sh5Var.x) {
            sh5Var.w.a(z2, z);
        }
    }
}
