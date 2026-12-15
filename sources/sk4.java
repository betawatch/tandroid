// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sk4 extends eoa {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ cg9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk4(tk4 tk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = tk4Var;
    }

    @Override // eoa
    public final boolean d(ab7 ab7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        cg9 cg9Var = this.n0;
        switch (b) {
            case 0:
                yk4 yk4Var = ((tk4) cg9Var).w;
                if (ab7.T4(ab7Var.k) || ab7Var.i4()) {
                    boolean Q = MediaController.y().Q(ab7Var);
                    MediaController.y().q0(Q ? yk4Var.f : null, false);
                    return Q;
                }
                if (!ab7Var.K3()) {
                    return false;
                }
                String str = yk4Var.R;
                long j = yk4Var.F;
                long j2 = yk4Var.I;
                uu6 uu6Var = new uu6(str, j, j2, j2, yk4Var.E);
                uu6Var.g = yk4Var.O;
                uu6Var.h = yk4Var.w;
                uu6Var.f = yk4Var.P;
                uu6Var.i = yk4Var.K;
                return MediaController.y().m0(yk4Var.f, ab7Var, 0L, true, uu6Var, 0L);
            case 1:
                lra lraVar = (lra) cg9Var;
                if (ab7.T4(ab7Var.k) || ab7Var.i4()) {
                    boolean Q2 = MediaController.y().Q(ab7Var);
                    MediaController.y().q0(Q2 ? lraVar.d : null, false);
                    if (ab7Var.i4()) {
                        MediaController.y().i0(false);
                    }
                    return Q2;
                }
                if (!ab7Var.K3()) {
                    return false;
                }
                MediaController y = MediaController.y();
                ArrayList arrayList = lraVar.d;
                qsa qsaVar = lraVar.w;
                long j3 = qsaVar.f1;
                playlistTopicId = qsaVar.getPlaylistTopicId();
                return y.m0(arrayList, ab7Var, j3, true, null, playlistTopicId);
            default:
                dsa dsaVar = (dsa) cg9Var;
                byte b2 = dsaVar.d;
                qsa qsaVar2 = dsaVar.f;
                if (ab7.T4(ab7Var.k) || ab7Var.i4()) {
                    boolean Q3 = MediaController.y().Q(ab7Var);
                    MediaController.y().q0(Q3 ? qsaVar2.w1[b2].a : null, false);
                    return Q3;
                }
                if (!ab7Var.K3()) {
                    return false;
                }
                MediaController y2 = MediaController.y();
                ArrayList arrayList2 = qsaVar2.w1[b2].a;
                long j4 = qsaVar2.f1;
                playlistTopicId2 = qsaVar2.getPlaylistTopicId();
                return y2.m0(arrayList2, ab7Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sk4(cg9 cg9Var, Context context, yxb yxbVar, byte b) {
        super(0, yxbVar, context);
        this.m0 = b;
        this.n0 = cg9Var;
    }
}
