// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class oj4 extends kka {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ lc9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj4(pj4 pj4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = pj4Var;
    }

    @Override // kka
    public final boolean d(u87 u87Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        lc9 lc9Var = this.n0;
        switch (b) {
            case 0:
                uj4 uj4Var = ((pj4) lc9Var).w;
                if (u87.R4(u87Var.k) || u87Var.h4()) {
                    boolean V = MediaController.z().V(u87Var);
                    MediaController.z().u0(V ? uj4Var.f : null, false);
                    return V;
                }
                if (!u87Var.J3()) {
                    return false;
                }
                String str = uj4Var.R;
                long j = uj4Var.F;
                long j2 = uj4Var.I;
                ns6 ns6Var = new ns6(str, j, j2, j2, uj4Var.E);
                ns6Var.g = uj4Var.O;
                ns6Var.h = uj4Var.w;
                ns6Var.f = uj4Var.P;
                ns6Var.i = uj4Var.K;
                return MediaController.z().q0(uj4Var.f, u87Var, 0L, true, ns6Var, 0L);
            case 1:
                qna qnaVar = (qna) lc9Var;
                if (u87.R4(u87Var.k) || u87Var.h4()) {
                    boolean V2 = MediaController.z().V(u87Var);
                    MediaController.z().u0(V2 ? qnaVar.d : null, false);
                    if (u87Var.h4()) {
                        MediaController.z().m0(false);
                    }
                    return V2;
                }
                if (!u87Var.J3()) {
                    return false;
                }
                MediaController z = MediaController.z();
                ArrayList arrayList = qnaVar.d;
                uoa uoaVar = qnaVar.w;
                long j3 = uoaVar.f1;
                playlistTopicId = uoaVar.getPlaylistTopicId();
                return z.q0(arrayList, u87Var, j3, true, null, playlistTopicId);
            default:
                hoa hoaVar = (hoa) lc9Var;
                byte b2 = hoaVar.d;
                uoa uoaVar2 = hoaVar.f;
                if (u87.R4(u87Var.k) || u87Var.h4()) {
                    boolean V3 = MediaController.z().V(u87Var);
                    MediaController.z().u0(V3 ? uoaVar2.w1[b2].a : null, false);
                    return V3;
                }
                if (!u87Var.J3()) {
                    return false;
                }
                MediaController z2 = MediaController.z();
                ArrayList arrayList2 = uoaVar2.w1[b2].a;
                long j4 = uoaVar2.f1;
                playlistTopicId2 = uoaVar2.getPlaylistTopicId();
                return z2.q0(arrayList2, u87Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oj4(lc9 lc9Var, Context context, stb stbVar, byte b) {
        super(0, stbVar, context);
        this.m0 = b;
        this.n0 = lc9Var;
    }
}
