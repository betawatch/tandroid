// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tk4 extends hoa {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ fg9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk4(uk4 uk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = uk4Var;
    }

    @Override // hoa
    public final boolean d(db7 db7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        fg9 fg9Var = this.n0;
        switch (b) {
            case 0:
                zk4 zk4Var = ((uk4) fg9Var).w;
                if (db7.T4(db7Var.k) || db7Var.i4()) {
                    boolean Q = MediaController.y().Q(db7Var);
                    MediaController.y().q0(Q ? zk4Var.f : null, false);
                    return Q;
                }
                if (!db7Var.K3()) {
                    return false;
                }
                String str = zk4Var.R;
                long j = zk4Var.F;
                long j2 = zk4Var.I;
                xu6 xu6Var = new xu6(str, j, j2, j2, zk4Var.E);
                xu6Var.g = zk4Var.O;
                xu6Var.h = zk4Var.w;
                xu6Var.f = zk4Var.P;
                xu6Var.i = zk4Var.K;
                return MediaController.y().m0(zk4Var.f, db7Var, 0L, true, xu6Var, 0L);
            case 1:
                ora oraVar = (ora) fg9Var;
                if (db7.T4(db7Var.k) || db7Var.i4()) {
                    boolean Q2 = MediaController.y().Q(db7Var);
                    MediaController.y().q0(Q2 ? oraVar.d : null, false);
                    if (db7Var.i4()) {
                        MediaController.y().i0(false);
                    }
                    return Q2;
                }
                if (!db7Var.K3()) {
                    return false;
                }
                MediaController y = MediaController.y();
                ArrayList arrayList = oraVar.d;
                tsa tsaVar = oraVar.w;
                long j3 = tsaVar.f1;
                playlistTopicId = tsaVar.getPlaylistTopicId();
                return y.m0(arrayList, db7Var, j3, true, null, playlistTopicId);
            default:
                gsa gsaVar = (gsa) fg9Var;
                byte b2 = gsaVar.d;
                tsa tsaVar2 = gsaVar.f;
                if (db7.T4(db7Var.k) || db7Var.i4()) {
                    boolean Q3 = MediaController.y().Q(db7Var);
                    MediaController.y().q0(Q3 ? tsaVar2.w1[b2].a : null, false);
                    return Q3;
                }
                if (!db7Var.K3()) {
                    return false;
                }
                MediaController y2 = MediaController.y();
                ArrayList arrayList2 = tsaVar2.w1[b2].a;
                long j4 = tsaVar2.f1;
                playlistTopicId2 = tsaVar2.getPlaylistTopicId();
                return y2.m0(arrayList2, db7Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tk4(fg9 fg9Var, Context context, cyb cybVar, byte b) {
        super(0, cybVar, context);
        this.m0 = b;
        this.n0 = fg9Var;
    }
}
