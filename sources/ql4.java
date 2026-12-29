// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ql4 extends yoa {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ Object q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql4(rl4 rl4Var, Context context) {
        super(1, null, context);
        this.p0 = (byte) 0;
        this.q0 = rl4Var;
    }

    @Override // yoa
    public final boolean d(dc7 dc7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        long playlistTopicId3;
        byte b = this.p0;
        Object obj = this.q0;
        switch (b) {
            case 0:
                vl4 vl4Var = ((rl4) obj).w;
                if (dc7.f5(dc7Var.k) || dc7Var.u4()) {
                    boolean Q = MediaController.x().Q(dc7Var);
                    MediaController.x().q0(Q ? vl4Var.f : null, false);
                    return Q;
                }
                if (!dc7Var.W3()) {
                    return false;
                }
                String str = vl4Var.U;
                long j = vl4Var.I;
                long j2 = vl4Var.L;
                cw6 cw6Var = new cw6(str, j, j2, j2, vl4Var.H);
                cw6Var.g = vl4Var.R;
                cw6Var.h = vl4Var.w;
                cw6Var.f = vl4Var.S;
                cw6Var.i = vl4Var.N;
                return MediaController.x().m0(vl4Var.f, dc7Var, 0L, true, cw6Var, 0L);
            case 1:
                nsa nsaVar = (nsa) obj;
                dsa[] dsaVarArr = nsaVar.i1;
                if (dc7.f5(dc7Var.k) || dc7Var.u4()) {
                    boolean Q2 = MediaController.x().Q(dc7Var);
                    MediaController.x().q0(Q2 ? dsaVarArr[4].a : null, false);
                    return Q2;
                }
                if (!dc7Var.W3()) {
                    return false;
                }
                MediaController x = MediaController.x();
                ArrayList arrayList = dsaVarArr[4].a;
                long j3 = nsaVar.V0;
                playlistTopicId = nsaVar.getPlaylistTopicId();
                return x.m0(arrayList, dc7Var, j3, true, null, playlistTopicId);
            case 2:
                mra mraVar = (mra) obj;
                if (dc7.f5(dc7Var.k) || dc7Var.u4()) {
                    boolean Q3 = MediaController.x().Q(dc7Var);
                    MediaController.x().q0(Q3 ? mraVar.d : null, false);
                    if (dc7Var.u4()) {
                        MediaController.x().i0(false);
                    }
                    return Q3;
                }
                if (!dc7Var.W3()) {
                    return false;
                }
                MediaController x2 = MediaController.x();
                ArrayList arrayList2 = mraVar.d;
                nsa nsaVar2 = mraVar.w;
                long j4 = nsaVar2.V0;
                playlistTopicId2 = nsaVar2.getPlaylistTopicId();
                return x2.m0(arrayList2, dc7Var, j4, true, null, playlistTopicId2);
            default:
                bsa bsaVar = (bsa) obj;
                byte b2 = bsaVar.d;
                nsa nsaVar3 = bsaVar.f;
                if (dc7.f5(dc7Var.k) || dc7Var.u4()) {
                    boolean Q4 = MediaController.x().Q(dc7Var);
                    MediaController.x().q0(Q4 ? nsaVar3.i1[b2].a : null, false);
                    return Q4;
                }
                if (!dc7Var.W3()) {
                    return false;
                }
                MediaController x3 = MediaController.x();
                ArrayList arrayList3 = nsaVar3.i1[b2].a;
                long j5 = nsaVar3.V0;
                playlistTopicId3 = nsaVar3.getPlaylistTopicId();
                return x3.m0(arrayList3, dc7Var, j5, true, null, playlistTopicId3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ql4(Object obj, Context context, ule uleVar, byte b) {
        super(0, uleVar, context);
        this.p0 = b;
        this.q0 = obj;
    }
}
