// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ak4 extends cma {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ be9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak4(bk4 bk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = bk4Var;
    }

    @Override // cma
    public final boolean d(k97 k97Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        be9 be9Var = this.n0;
        switch (b) {
            case 0:
                gk4 gk4Var = ((bk4) be9Var).w;
                if (k97.R4(k97Var.k) || k97Var.h4()) {
                    boolean V = MediaController.z().V(k97Var);
                    MediaController.z().u0(V ? gk4Var.f : null, false);
                    return V;
                }
                if (!k97Var.J3()) {
                    return false;
                }
                String str = gk4Var.R;
                long j = gk4Var.F;
                long j2 = gk4Var.I;
                dt6 dt6Var = new dt6(str, j, j2, j2, gk4Var.E);
                dt6Var.g = gk4Var.O;
                dt6Var.h = gk4Var.w;
                dt6Var.f = gk4Var.P;
                dt6Var.i = gk4Var.K;
                return MediaController.z().q0(gk4Var.f, k97Var, 0L, true, dt6Var, 0L);
            case 1:
                kpa kpaVar = (kpa) be9Var;
                if (k97.R4(k97Var.k) || k97Var.h4()) {
                    boolean V2 = MediaController.z().V(k97Var);
                    MediaController.z().u0(V2 ? kpaVar.d : null, false);
                    if (k97Var.h4()) {
                        MediaController.z().m0(false);
                    }
                    return V2;
                }
                if (!k97Var.J3()) {
                    return false;
                }
                MediaController z = MediaController.z();
                ArrayList arrayList = kpaVar.d;
                oqa oqaVar = kpaVar.w;
                long j3 = oqaVar.f1;
                playlistTopicId = oqaVar.getPlaylistTopicId();
                return z.q0(arrayList, k97Var, j3, true, null, playlistTopicId);
            default:
                bqa bqaVar = (bqa) be9Var;
                byte b2 = bqaVar.d;
                oqa oqaVar2 = bqaVar.f;
                if (k97.R4(k97Var.k) || k97Var.h4()) {
                    boolean V3 = MediaController.z().V(k97Var);
                    MediaController.z().u0(V3 ? oqaVar2.w1[b2].a : null, false);
                    return V3;
                }
                if (!k97Var.J3()) {
                    return false;
                }
                MediaController z2 = MediaController.z();
                ArrayList arrayList2 = oqaVar2.w1[b2].a;
                long j4 = oqaVar2.f1;
                playlistTopicId2 = oqaVar2.getPlaylistTopicId();
                return z2.q0(arrayList2, k97Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ak4(be9 be9Var, Context context, nvb nvbVar, byte b) {
        super(0, nvbVar, context);
        this.m0 = b;
        this.n0 = be9Var;
    }
}
