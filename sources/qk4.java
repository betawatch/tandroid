// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qk4 extends boa {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ zf9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk4(rk4 rk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = rk4Var;
    }

    @Override // boa
    public final boolean d(xa7 xa7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        zf9 zf9Var = this.n0;
        switch (b) {
            case 0:
                wk4 wk4Var = ((rk4) zf9Var).w;
                if (xa7.T4(xa7Var.k) || xa7Var.i4()) {
                    boolean Q = MediaController.y().Q(xa7Var);
                    MediaController.y().q0(Q ? wk4Var.f : null, false);
                    return Q;
                }
                if (!xa7Var.K3()) {
                    return false;
                }
                String str = wk4Var.R;
                long j = wk4Var.F;
                long j2 = wk4Var.I;
                ru6 ru6Var = new ru6(str, j, j2, j2, wk4Var.E);
                ru6Var.g = wk4Var.O;
                ru6Var.h = wk4Var.w;
                ru6Var.f = wk4Var.P;
                ru6Var.i = wk4Var.K;
                return MediaController.y().m0(wk4Var.f, xa7Var, 0L, true, ru6Var, 0L);
            case 1:
                ira iraVar = (ira) zf9Var;
                if (xa7.T4(xa7Var.k) || xa7Var.i4()) {
                    boolean Q2 = MediaController.y().Q(xa7Var);
                    MediaController.y().q0(Q2 ? iraVar.d : null, false);
                    if (xa7Var.i4()) {
                        MediaController.y().i0(false);
                    }
                    return Q2;
                }
                if (!xa7Var.K3()) {
                    return false;
                }
                MediaController y = MediaController.y();
                ArrayList arrayList = iraVar.d;
                nsa nsaVar = iraVar.w;
                long j3 = nsaVar.f1;
                playlistTopicId = nsaVar.getPlaylistTopicId();
                return y.m0(arrayList, xa7Var, j3, true, null, playlistTopicId);
            default:
                asa asaVar = (asa) zf9Var;
                byte b2 = asaVar.d;
                nsa nsaVar2 = asaVar.f;
                if (xa7.T4(xa7Var.k) || xa7Var.i4()) {
                    boolean Q3 = MediaController.y().Q(xa7Var);
                    MediaController.y().q0(Q3 ? nsaVar2.w1[b2].a : null, false);
                    return Q3;
                }
                if (!xa7Var.K3()) {
                    return false;
                }
                MediaController y2 = MediaController.y();
                ArrayList arrayList2 = nsaVar2.w1[b2].a;
                long j4 = nsaVar2.f1;
                playlistTopicId2 = nsaVar2.getPlaylistTopicId();
                return y2.m0(arrayList2, xa7Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qk4(zf9 zf9Var, Context context, rxb rxbVar, byte b) {
        super(0, rxbVar, context);
        this.m0 = b;
        this.n0 = zf9Var;
    }
}
