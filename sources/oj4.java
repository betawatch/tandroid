// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class oj4 extends kka {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ lc9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj4(pj4 pj4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = pj4Var;
    }

    @Override // kka
    public final boolean d(t87 t87Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        lc9 lc9Var = this.n0;
        switch (b) {
            case 0:
                uj4 uj4Var = ((pj4) lc9Var).w;
                if (t87.Q4(t87Var.k) || t87Var.g4()) {
                    boolean U = MediaController.y().U(t87Var);
                    MediaController.y().t0(U ? uj4Var.f : null, false);
                    return U;
                }
                if (!t87Var.I3()) {
                    return false;
                }
                String str = uj4Var.R;
                long j = uj4Var.F;
                long j2 = uj4Var.I;
                ms6 ms6Var = new ms6(str, j, j2, j2, uj4Var.E);
                ms6Var.g = uj4Var.O;
                ms6Var.h = uj4Var.w;
                ms6Var.f = uj4Var.P;
                ms6Var.i = uj4Var.K;
                return MediaController.y().p0(uj4Var.f, t87Var, 0L, true, ms6Var, 0L);
            case 1:
                qna qnaVar = (qna) lc9Var;
                if (t87.Q4(t87Var.k) || t87Var.g4()) {
                    boolean U2 = MediaController.y().U(t87Var);
                    MediaController.y().t0(U2 ? qnaVar.d : null, false);
                    if (t87Var.g4()) {
                        MediaController.y().l0(false);
                    }
                    return U2;
                }
                if (!t87Var.I3()) {
                    return false;
                }
                MediaController y = MediaController.y();
                ArrayList arrayList = qnaVar.d;
                uoa uoaVar = qnaVar.w;
                long j3 = uoaVar.f1;
                playlistTopicId = uoaVar.getPlaylistTopicId();
                return y.p0(arrayList, t87Var, j3, true, null, playlistTopicId);
            default:
                hoa hoaVar = (hoa) lc9Var;
                byte b2 = hoaVar.d;
                uoa uoaVar2 = hoaVar.f;
                if (t87.Q4(t87Var.k) || t87Var.g4()) {
                    boolean U3 = MediaController.y().U(t87Var);
                    MediaController.y().t0(U3 ? uoaVar2.w1[b2].a : null, false);
                    return U3;
                }
                if (!t87Var.I3()) {
                    return false;
                }
                MediaController y2 = MediaController.y();
                ArrayList arrayList2 = uoaVar2.w1[b2].a;
                long j4 = uoaVar2.f1;
                playlistTopicId2 = uoaVar2.getPlaylistTopicId();
                return y2.p0(arrayList2, t87Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oj4(lc9 lc9Var, Context context, stb stbVar, byte b) {
        super(0, stbVar, context);
        this.m0 = b;
        this.n0 = lc9Var;
    }
}
