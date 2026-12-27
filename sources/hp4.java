// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hp4 extends nwa {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ on9 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp4(ip4 ip4Var, Context context) {
        super(1, null, context);
        this.p0 = (byte) 0;
        this.q0 = ip4Var;
    }

    @Override // nwa
    public final boolean d(hh7 hh7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.p0;
        on9 on9Var = this.q0;
        switch (b) {
            case 0:
                np4 np4Var = ((ip4) on9Var).w;
                if (hh7.d5(hh7Var.k) || hh7Var.s4()) {
                    boolean Q = MediaController.x().Q(hh7Var);
                    MediaController.x().q0(Q ? np4Var.f : null, false);
                    return Q;
                }
                if (!hh7Var.U3()) {
                    return false;
                }
                String str = np4Var.U;
                long j = np4Var.I;
                long j2 = np4Var.L;
                g17 g17Var = new g17(str, j, j2, j2, np4Var.H);
                g17Var.g = np4Var.R;
                g17Var.h = np4Var.w;
                g17Var.f = np4Var.S;
                g17Var.i = np4Var.N;
                return MediaController.x().m0(np4Var.f, hh7Var, 0L, true, g17Var, 0L);
            case 1:
                qza qzaVar = (qza) on9Var;
                if (hh7.d5(hh7Var.k) || hh7Var.s4()) {
                    boolean Q2 = MediaController.x().Q(hh7Var);
                    MediaController.x().q0(Q2 ? qzaVar.d : null, false);
                    if (hh7Var.s4()) {
                        MediaController.x().i0(false);
                    }
                    return Q2;
                }
                if (!hh7Var.U3()) {
                    return false;
                }
                MediaController x = MediaController.x();
                ArrayList arrayList = qzaVar.d;
                t0b t0bVar = qzaVar.w;
                long j3 = t0bVar.V0;
                playlistTopicId = t0bVar.getPlaylistTopicId();
                return x.m0(arrayList, hh7Var, j3, true, null, playlistTopicId);
            default:
                g0b g0bVar = (g0b) on9Var;
                byte b2 = g0bVar.d;
                t0b t0bVar2 = g0bVar.f;
                if (hh7.d5(hh7Var.k) || hh7Var.s4()) {
                    boolean Q3 = MediaController.x().Q(hh7Var);
                    MediaController.x().q0(Q3 ? t0bVar2.i1[b2].a : null, false);
                    return Q3;
                }
                if (!hh7Var.U3()) {
                    return false;
                }
                MediaController x2 = MediaController.x();
                ArrayList arrayList2 = t0bVar2.i1[b2].a;
                long j4 = t0bVar2.V0;
                playlistTopicId2 = t0bVar2.getPlaylistTopicId();
                return x2.m0(arrayList2, hh7Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hp4(on9 on9Var, Context context, bqd bqdVar, byte b) {
        super(0, bqdVar, context);
        this.p0 = b;
        this.q0 = on9Var;
    }
}
