// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pk4 extends fqa {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ ai9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk4(qk4 qk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = qk4Var;
    }

    @Override // fqa
    public final boolean d(fc7 fc7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ai9 ai9Var = this.n0;
        switch (b) {
            case 0:
                vk4 vk4Var = ((qk4) ai9Var).w;
                if (fc7.b5(fc7Var.k) || fc7Var.q4()) {
                    boolean Q = MediaController.y().Q(fc7Var);
                    MediaController.y().q0(Q ? vk4Var.f : null, false);
                    return Q;
                }
                if (!fc7Var.S3()) {
                    return false;
                }
                String str = vk4Var.R;
                long j = vk4Var.F;
                long j2 = vk4Var.I;
                yv6 yv6Var = new yv6(str, j, j2, j2, vk4Var.E);
                yv6Var.g = vk4Var.O;
                yv6Var.h = vk4Var.w;
                yv6Var.f = vk4Var.P;
                yv6Var.i = vk4Var.K;
                return MediaController.y().m0(vk4Var.f, fc7Var, 0L, true, yv6Var, 0L);
            case 1:
                hta htaVar = (hta) ai9Var;
                if (fc7.b5(fc7Var.k) || fc7Var.q4()) {
                    boolean Q2 = MediaController.y().Q(fc7Var);
                    MediaController.y().q0(Q2 ? htaVar.d : null, false);
                    if (fc7Var.q4()) {
                        MediaController.y().i0(false);
                    }
                    return Q2;
                }
                if (!fc7Var.S3()) {
                    return false;
                }
                MediaController y = MediaController.y();
                ArrayList arrayList = htaVar.d;
                kua kuaVar = htaVar.w;
                long j3 = kuaVar.S0;
                playlistTopicId = kuaVar.getPlaylistTopicId();
                return y.m0(arrayList, fc7Var, j3, true, null, playlistTopicId);
            default:
                xta xtaVar = (xta) ai9Var;
                byte b2 = xtaVar.d;
                kua kuaVar2 = xtaVar.f;
                if (fc7.b5(fc7Var.k) || fc7Var.q4()) {
                    boolean Q3 = MediaController.y().Q(fc7Var);
                    MediaController.y().q0(Q3 ? kuaVar2.f1[b2].a : null, false);
                    return Q3;
                }
                if (!fc7Var.S3()) {
                    return false;
                }
                MediaController y2 = MediaController.y();
                ArrayList arrayList2 = kuaVar2.f1[b2].a;
                long j4 = kuaVar2.S0;
                playlistTopicId2 = kuaVar2.getPlaylistTopicId();
                return y2.m0(arrayList2, fc7Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pk4(ai9 ai9Var, Context context, k0c k0cVar, byte b) {
        super(0, k0cVar, context);
        this.m0 = b;
        this.n0 = ai9Var;
    }
}
