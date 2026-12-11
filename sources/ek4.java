// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ek4 extends rma {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ xe9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek4(fk4 fk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = fk4Var;
    }

    @Override // rma
    public final boolean d(ca7 ca7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        xe9 xe9Var = this.n0;
        switch (b) {
            case 0:
                kk4 kk4Var = ((fk4) xe9Var).w;
                if (ca7.R4(ca7Var.k) || ca7Var.h4()) {
                    boolean R = MediaController.y().R(ca7Var);
                    MediaController.y().r0(R ? kk4Var.f : null, false);
                    return R;
                }
                if (!ca7Var.J3()) {
                    return false;
                }
                String str = kk4Var.R;
                long j = kk4Var.F;
                long j2 = kk4Var.I;
                wt6 wt6Var = new wt6(str, j, j2, j2, kk4Var.E);
                wt6Var.g = kk4Var.O;
                wt6Var.h = kk4Var.w;
                wt6Var.f = kk4Var.P;
                wt6Var.i = kk4Var.K;
                return MediaController.y().n0(kk4Var.f, ca7Var, 0L, true, wt6Var, 0L);
            case 1:
                aqa aqaVar = (aqa) xe9Var;
                if (ca7.R4(ca7Var.k) || ca7Var.h4()) {
                    boolean R2 = MediaController.y().R(ca7Var);
                    MediaController.y().r0(R2 ? aqaVar.d : null, false);
                    if (ca7Var.h4()) {
                        MediaController.y().j0(false);
                    }
                    return R2;
                }
                if (!ca7Var.J3()) {
                    return false;
                }
                MediaController y = MediaController.y();
                ArrayList arrayList = aqaVar.d;
                era eraVar = aqaVar.w;
                long j3 = eraVar.f1;
                playlistTopicId = eraVar.getPlaylistTopicId();
                return y.n0(arrayList, ca7Var, j3, true, null, playlistTopicId);
            default:
                rqa rqaVar = (rqa) xe9Var;
                byte b2 = rqaVar.d;
                era eraVar2 = rqaVar.f;
                if (ca7.R4(ca7Var.k) || ca7Var.h4()) {
                    boolean R3 = MediaController.y().R(ca7Var);
                    MediaController.y().r0(R3 ? eraVar2.w1[b2].a : null, false);
                    return R3;
                }
                if (!ca7Var.J3()) {
                    return false;
                }
                MediaController y2 = MediaController.y();
                ArrayList arrayList2 = eraVar2.w1[b2].a;
                long j4 = eraVar2.f1;
                playlistTopicId2 = eraVar2.getPlaylistTopicId();
                return y2.n0(arrayList2, ca7Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ek4(xe9 xe9Var, Context context, ewb ewbVar, byte b) {
        super(0, ewbVar, context);
        this.m0 = b;
        this.n0 = xe9Var;
    }
}
