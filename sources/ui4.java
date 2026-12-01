// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ui4 extends tja {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ sb9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui4(vi4 vi4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = vi4Var;
    }

    @Override // tja
    public final boolean d(a87 a87Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        sb9 sb9Var = this.n0;
        switch (b) {
            case 0:
                aj4 aj4Var = ((vi4) sb9Var).w;
                if (a87.Q4(a87Var.k) || a87Var.g4()) {
                    boolean V = MediaController.z().V(a87Var);
                    MediaController.z().u0(V ? aj4Var.f : null, false);
                    return V;
                }
                if (!a87Var.I3()) {
                    return false;
                }
                String str = aj4Var.R;
                long j = aj4Var.F;
                long j2 = aj4Var.I;
                tr6 tr6Var = new tr6(str, j, j2, j2, aj4Var.E);
                tr6Var.g = aj4Var.O;
                tr6Var.h = aj4Var.w;
                tr6Var.f = aj4Var.P;
                tr6Var.i = aj4Var.K;
                return MediaController.z().q0(aj4Var.f, a87Var, 0L, true, tr6Var, 0L);
            case 1:
                bna bnaVar = (bna) sb9Var;
                if (a87.Q4(a87Var.k) || a87Var.g4()) {
                    boolean V2 = MediaController.z().V(a87Var);
                    MediaController.z().u0(V2 ? bnaVar.d : null, false);
                    if (a87Var.g4()) {
                        MediaController.z().m0(false);
                    }
                    return V2;
                }
                if (!a87Var.I3()) {
                    return false;
                }
                MediaController z = MediaController.z();
                ArrayList arrayList = bnaVar.d;
                eoa eoaVar = bnaVar.w;
                long j3 = eoaVar.f1;
                playlistTopicId = eoaVar.getPlaylistTopicId();
                return z.q0(arrayList, a87Var, j3, true, null, playlistTopicId);
            default:
                rna rnaVar = (rna) sb9Var;
                byte b2 = rnaVar.d;
                eoa eoaVar2 = rnaVar.f;
                if (a87.Q4(a87Var.k) || a87Var.g4()) {
                    boolean V3 = MediaController.z().V(a87Var);
                    MediaController.z().u0(V3 ? eoaVar2.w1[b2].a : null, false);
                    return V3;
                }
                if (!a87Var.I3()) {
                    return false;
                }
                MediaController z2 = MediaController.z();
                ArrayList arrayList2 = eoaVar2.w1[b2].a;
                long j4 = eoaVar2.f1;
                playlistTopicId2 = eoaVar2.getPlaylistTopicId();
                return z2.q0(arrayList2, a87Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui4(sb9 sb9Var, Context context, ysb ysbVar, byte b) {
        super(0, ysbVar, context);
        this.m0 = b;
        this.n0 = sb9Var;
    }
}
