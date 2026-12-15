// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tk4 extends foa {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ dg9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk4(uk4 uk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = uk4Var;
    }

    @Override // foa
    public final boolean d(bb7 bb7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        dg9 dg9Var = this.n0;
        switch (b) {
            case 0:
                zk4 zk4Var = ((uk4) dg9Var).w;
                if (bb7.T4(bb7Var.k) || bb7Var.i4()) {
                    boolean Q = MediaController.y().Q(bb7Var);
                    MediaController.y().q0(Q ? zk4Var.f : null, false);
                    return Q;
                }
                if (!bb7Var.K3()) {
                    return false;
                }
                String str = zk4Var.R;
                long j = zk4Var.F;
                long j2 = zk4Var.I;
                vu6 vu6Var = new vu6(str, j, j2, j2, zk4Var.E);
                vu6Var.g = zk4Var.O;
                vu6Var.h = zk4Var.w;
                vu6Var.f = zk4Var.P;
                vu6Var.i = zk4Var.K;
                return MediaController.y().m0(zk4Var.f, bb7Var, 0L, true, vu6Var, 0L);
            case 1:
                mra mraVar = (mra) dg9Var;
                if (bb7.T4(bb7Var.k) || bb7Var.i4()) {
                    boolean Q2 = MediaController.y().Q(bb7Var);
                    MediaController.y().q0(Q2 ? mraVar.d : null, false);
                    if (bb7Var.i4()) {
                        MediaController.y().i0(false);
                    }
                    return Q2;
                }
                if (!bb7Var.K3()) {
                    return false;
                }
                MediaController y = MediaController.y();
                ArrayList arrayList = mraVar.d;
                rsa rsaVar = mraVar.w;
                long j3 = rsaVar.f1;
                playlistTopicId = rsaVar.getPlaylistTopicId();
                return y.m0(arrayList, bb7Var, j3, true, null, playlistTopicId);
            default:
                esa esaVar = (esa) dg9Var;
                byte b2 = esaVar.d;
                rsa rsaVar2 = esaVar.f;
                if (bb7.T4(bb7Var.k) || bb7Var.i4()) {
                    boolean Q3 = MediaController.y().Q(bb7Var);
                    MediaController.y().q0(Q3 ? rsaVar2.w1[b2].a : null, false);
                    return Q3;
                }
                if (!bb7Var.K3()) {
                    return false;
                }
                MediaController y2 = MediaController.y();
                ArrayList arrayList2 = rsaVar2.w1[b2].a;
                long j4 = rsaVar2.f1;
                playlistTopicId2 = rsaVar2.getPlaylistTopicId();
                return y2.m0(arrayList2, bb7Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tk4(dg9 dg9Var, Context context, ayb aybVar, byte b) {
        super(0, aybVar, context);
        this.m0 = b;
        this.n0 = dg9Var;
    }
}
