// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nj4 extends jka {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ kc9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj4(oj4 oj4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = oj4Var;
    }

    @Override // jka
    public final boolean d(s87 s87Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        kc9 kc9Var = this.n0;
        switch (b) {
            case 0:
                tj4 tj4Var = ((oj4) kc9Var).w;
                if (s87.Q4(s87Var.k) || s87Var.g4()) {
                    boolean U = MediaController.y().U(s87Var);
                    MediaController.y().t0(U ? tj4Var.f : null, false);
                    return U;
                }
                if (!s87Var.I3()) {
                    return false;
                }
                String str = tj4Var.R;
                long j = tj4Var.F;
                long j2 = tj4Var.I;
                ls6 ls6Var = new ls6(str, j, j2, j2, tj4Var.E);
                ls6Var.g = tj4Var.O;
                ls6Var.h = tj4Var.w;
                ls6Var.f = tj4Var.P;
                ls6Var.i = tj4Var.K;
                return MediaController.y().p0(tj4Var.f, s87Var, 0L, true, ls6Var, 0L);
            case 1:
                pna pnaVar = (pna) kc9Var;
                if (s87.Q4(s87Var.k) || s87Var.g4()) {
                    boolean U2 = MediaController.y().U(s87Var);
                    MediaController.y().t0(U2 ? pnaVar.d : null, false);
                    if (s87Var.g4()) {
                        MediaController.y().l0(false);
                    }
                    return U2;
                }
                if (!s87Var.I3()) {
                    return false;
                }
                MediaController y = MediaController.y();
                ArrayList arrayList = pnaVar.d;
                toa toaVar = pnaVar.w;
                long j3 = toaVar.f1;
                playlistTopicId = toaVar.getPlaylistTopicId();
                return y.p0(arrayList, s87Var, j3, true, null, playlistTopicId);
            default:
                goa goaVar = (goa) kc9Var;
                byte b2 = goaVar.d;
                toa toaVar2 = goaVar.f;
                if (s87.Q4(s87Var.k) || s87Var.g4()) {
                    boolean U3 = MediaController.y().U(s87Var);
                    MediaController.y().t0(U3 ? toaVar2.w1[b2].a : null, false);
                    return U3;
                }
                if (!s87Var.I3()) {
                    return false;
                }
                MediaController y2 = MediaController.y();
                ArrayList arrayList2 = toaVar2.w1[b2].a;
                long j4 = toaVar2.f1;
                playlistTopicId2 = toaVar2.getPlaylistTopicId();
                return y2.p0(arrayList2, s87Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nj4(kc9 kc9Var, Context context, rtb rtbVar, byte b) {
        super(0, rtbVar, context);
        this.m0 = b;
        this.n0 = kc9Var;
    }
}
