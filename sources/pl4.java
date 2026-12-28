// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pl4 extends dna {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ Object q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl4(ql4 ql4Var, Context context) {
        super(1, null, context);
        this.p0 = (byte) 0;
        this.q0 = ql4Var;
    }

    @Override // dna
    public final boolean d(xa7 xa7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        long playlistTopicId3;
        byte b = this.p0;
        Object obj = this.q0;
        switch (b) {
            case 0:
                ul4 ul4Var = ((ql4) obj).w;
                if (xa7.e5(xa7Var.k) || xa7Var.t4()) {
                    boolean Q = MediaController.x().Q(xa7Var);
                    MediaController.x().q0(Q ? ul4Var.f : null, false);
                    return Q;
                }
                if (!xa7Var.V3()) {
                    return false;
                }
                String str = ul4Var.U;
                long j = ul4Var.I;
                long j2 = ul4Var.L;
                vu6 vu6Var = new vu6(str, j, j2, j2, ul4Var.H);
                vu6Var.g = ul4Var.R;
                vu6Var.h = ul4Var.w;
                vu6Var.f = ul4Var.S;
                vu6Var.i = ul4Var.N;
                return MediaController.x().m0(ul4Var.f, xa7Var, 0L, true, vu6Var, 0L);
            case 1:
                uqa uqaVar = (uqa) obj;
                kqa[] kqaVarArr = uqaVar.i1;
                if (xa7.e5(xa7Var.k) || xa7Var.t4()) {
                    boolean Q2 = MediaController.x().Q(xa7Var);
                    MediaController.x().q0(Q2 ? kqaVarArr[4].a : null, false);
                    return Q2;
                }
                if (!xa7Var.V3()) {
                    return false;
                }
                MediaController x = MediaController.x();
                ArrayList arrayList = kqaVarArr[4].a;
                long j3 = uqaVar.V0;
                playlistTopicId = uqaVar.getPlaylistTopicId();
                return x.m0(arrayList, xa7Var, j3, true, null, playlistTopicId);
            case 2:
                tpa tpaVar = (tpa) obj;
                if (xa7.e5(xa7Var.k) || xa7Var.t4()) {
                    boolean Q3 = MediaController.x().Q(xa7Var);
                    MediaController.x().q0(Q3 ? tpaVar.d : null, false);
                    if (xa7Var.t4()) {
                        MediaController.x().i0(false);
                    }
                    return Q3;
                }
                if (!xa7Var.V3()) {
                    return false;
                }
                MediaController x2 = MediaController.x();
                ArrayList arrayList2 = tpaVar.d;
                uqa uqaVar2 = tpaVar.w;
                long j4 = uqaVar2.V0;
                playlistTopicId2 = uqaVar2.getPlaylistTopicId();
                return x2.m0(arrayList2, xa7Var, j4, true, null, playlistTopicId2);
            default:
                iqa iqaVar = (iqa) obj;
                byte b2 = iqaVar.d;
                uqa uqaVar3 = iqaVar.f;
                if (xa7.e5(xa7Var.k) || xa7Var.t4()) {
                    boolean Q4 = MediaController.x().Q(xa7Var);
                    MediaController.x().q0(Q4 ? uqaVar3.i1[b2].a : null, false);
                    return Q4;
                }
                if (!xa7Var.V3()) {
                    return false;
                }
                MediaController x3 = MediaController.x();
                ArrayList arrayList3 = uqaVar3.i1[b2].a;
                long j5 = uqaVar3.V0;
                playlistTopicId3 = uqaVar3.getPlaylistTopicId();
                return x3.m0(arrayList3, xa7Var, j5, true, null, playlistTopicId3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pl4(Object obj, Context context, wie wieVar, byte b) {
        super(0, wieVar, context);
        this.p0 = b;
        this.q0 = obj;
    }
}
