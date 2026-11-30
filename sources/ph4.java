// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ph4 extends iha {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ k99 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph4(qh4 qh4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = qh4Var;
    }

    @Override // iha
    public final boolean d(y57 y57Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        k99 k99Var = this.n0;
        switch (b) {
            case 0:
                vh4 vh4Var = ((qh4) k99Var).w;
                if (y57.Q4(y57Var.k) || y57Var.g4()) {
                    boolean W = MediaController.z().W(y57Var);
                    MediaController.z().v0(W ? vh4Var.f : null, false);
                    return W;
                }
                if (!y57Var.I3()) {
                    return false;
                }
                String str = vh4Var.R;
                long j = vh4Var.F;
                long j2 = vh4Var.I;
                sp6 sp6Var = new sp6(str, j, j2, j2, vh4Var.E);
                sp6Var.g = vh4Var.O;
                sp6Var.h = vh4Var.w;
                sp6Var.f = vh4Var.P;
                sp6Var.i = vh4Var.K;
                return MediaController.z().r0(vh4Var.f, y57Var, 0L, true, sp6Var, 0L);
            case 1:
                pka pkaVar = (pka) k99Var;
                if (y57.Q4(y57Var.k) || y57Var.g4()) {
                    boolean W2 = MediaController.z().W(y57Var);
                    MediaController.z().v0(W2 ? pkaVar.d : null, false);
                    if (y57Var.g4()) {
                        MediaController.z().n0(false);
                    }
                    return W2;
                }
                if (!y57Var.I3()) {
                    return false;
                }
                MediaController z = MediaController.z();
                ArrayList arrayList = pkaVar.d;
                sla slaVar = pkaVar.w;
                long j3 = slaVar.f1;
                playlistTopicId = slaVar.getPlaylistTopicId();
                return z.r0(arrayList, y57Var, j3, true, null, playlistTopicId);
            default:
                fla flaVar = (fla) k99Var;
                byte b2 = flaVar.d;
                sla slaVar2 = flaVar.f;
                if (y57.Q4(y57Var.k) || y57Var.g4()) {
                    boolean W3 = MediaController.z().W(y57Var);
                    MediaController.z().v0(W3 ? slaVar2.w1[b2].a : null, false);
                    return W3;
                }
                if (!y57Var.I3()) {
                    return false;
                }
                MediaController z2 = MediaController.z();
                ArrayList arrayList2 = slaVar2.w1[b2].a;
                long j4 = slaVar2.f1;
                playlistTopicId2 = slaVar2.getPlaylistTopicId();
                return z2.r0(arrayList2, y57Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ph4(k99 k99Var, Context context, kqb kqbVar, byte b) {
        super(0, kqbVar, context);
        this.m0 = b;
        this.n0 = k99Var;
    }
}
