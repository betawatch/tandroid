// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ek4 extends yma {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ gf9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek4(fk4 fk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = fk4Var;
    }

    @Override // yma
    public final boolean d(pa7 pa7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        gf9 gf9Var = this.n0;
        switch (b) {
            case 0:
                kk4 kk4Var = ((fk4) gf9Var).w;
                if (pa7.R4(pa7Var.k) || pa7Var.h4()) {
                    boolean V = MediaController.z().V(pa7Var);
                    MediaController.z().u0(V ? kk4Var.f : null, false);
                    return V;
                }
                if (!pa7Var.J3()) {
                    return false;
                }
                String str = kk4Var.R;
                long j = kk4Var.F;
                long j2 = kk4Var.I;
                iu6 iu6Var = new iu6(str, j, j2, j2, kk4Var.E);
                iu6Var.g = kk4Var.O;
                iu6Var.h = kk4Var.w;
                iu6Var.f = kk4Var.P;
                iu6Var.i = kk4Var.K;
                return MediaController.z().q0(kk4Var.f, pa7Var, 0L, true, iu6Var, 0L);
            case 1:
                gqa gqaVar = (gqa) gf9Var;
                if (pa7.R4(pa7Var.k) || pa7Var.h4()) {
                    boolean V2 = MediaController.z().V(pa7Var);
                    MediaController.z().u0(V2 ? gqaVar.d : null, false);
                    if (pa7Var.h4()) {
                        MediaController.z().m0(false);
                    }
                    return V2;
                }
                if (!pa7Var.J3()) {
                    return false;
                }
                MediaController z = MediaController.z();
                ArrayList arrayList = gqaVar.d;
                kra kraVar = gqaVar.w;
                long j3 = kraVar.f1;
                playlistTopicId = kraVar.getPlaylistTopicId();
                return z.q0(arrayList, pa7Var, j3, true, null, playlistTopicId);
            default:
                xqa xqaVar = (xqa) gf9Var;
                byte b2 = xqaVar.d;
                kra kraVar2 = xqaVar.f;
                if (pa7.R4(pa7Var.k) || pa7Var.h4()) {
                    boolean V3 = MediaController.z().V(pa7Var);
                    MediaController.z().u0(V3 ? kraVar2.w1[b2].a : null, false);
                    return V3;
                }
                if (!pa7Var.J3()) {
                    return false;
                }
                MediaController z2 = MediaController.z();
                ArrayList arrayList2 = kraVar2.w1[b2].a;
                long j4 = kraVar2.f1;
                playlistTopicId2 = kraVar2.getPlaylistTopicId();
                return z2.q0(arrayList2, pa7Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ek4(gf9 gf9Var, Context context, iwb iwbVar, byte b) {
        super(0, iwbVar, context);
        this.m0 = b;
        this.n0 = gf9Var;
    }
}
