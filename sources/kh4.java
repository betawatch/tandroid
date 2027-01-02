// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kh4 extends wda {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ Object q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh4(lh4 lh4Var, Context context) {
        super(1, null, context);
        this.p0 = (byte) 0;
        this.q0 = lh4Var;
    }

    @Override // wda
    public final boolean d(n57 n57Var) {
        long playlistTopicId;
        long playlistTopicId2;
        long playlistTopicId3;
        byte b = this.p0;
        Object obj = this.q0;
        switch (b) {
            case 0:
                oh4 oh4Var = ((lh4) obj).w;
                if (n57.f5(n57Var.k) || n57Var.u4()) {
                    boolean Q = MediaController.x().Q(n57Var);
                    MediaController.x().q0(Q ? oh4Var.f : null, false);
                    return Q;
                }
                if (!n57Var.W3()) {
                    return false;
                }
                String str = oh4Var.U;
                long j = oh4Var.I;
                long j2 = oh4Var.L;
                wp6 wp6Var = new wp6(str, j, j2, j2, oh4Var.H);
                wp6Var.g = oh4Var.R;
                wp6Var.h = oh4Var.w;
                wp6Var.f = oh4Var.S;
                wp6Var.i = oh4Var.N;
                return MediaController.x().m0(oh4Var.f, n57Var, 0L, true, wp6Var, 0L);
            case 1:
                yga ygaVar = (yga) obj;
                pga[] pgaVarArr = ygaVar.i1;
                if (n57.f5(n57Var.k) || n57Var.u4()) {
                    boolean Q2 = MediaController.x().Q(n57Var);
                    MediaController.x().q0(Q2 ? pgaVarArr[4].a : null, false);
                    return Q2;
                }
                if (!n57Var.W3()) {
                    return false;
                }
                MediaController x = MediaController.x();
                ArrayList arrayList = pgaVarArr[4].a;
                long j3 = ygaVar.V0;
                playlistTopicId = ygaVar.getPlaylistTopicId();
                return x.m0(arrayList, n57Var, j3, true, null, playlistTopicId);
            case 2:
                fga fgaVar = (fga) obj;
                if (n57.f5(n57Var.k) || n57Var.u4()) {
                    boolean Q3 = MediaController.x().Q(n57Var);
                    MediaController.x().q0(Q3 ? fgaVar.d : null, false);
                    if (n57Var.u4()) {
                        MediaController.x().i0(false);
                    }
                    return Q3;
                }
                if (!n57Var.W3()) {
                    return false;
                }
                MediaController x2 = MediaController.x();
                ArrayList arrayList2 = fgaVar.d;
                yga ygaVar2 = fgaVar.w;
                long j4 = ygaVar2.V0;
                playlistTopicId2 = ygaVar2.getPlaylistTopicId();
                return x2.m0(arrayList2, n57Var, j4, true, null, playlistTopicId2);
            default:
                oga ogaVar = (oga) obj;
                byte b2 = ogaVar.d;
                yga ygaVar3 = ogaVar.f;
                if (n57.f5(n57Var.k) || n57Var.u4()) {
                    boolean Q4 = MediaController.x().Q(n57Var);
                    MediaController.x().q0(Q4 ? ygaVar3.i1[b2].a : null, false);
                    return Q4;
                }
                if (!n57Var.W3()) {
                    return false;
                }
                MediaController x3 = MediaController.x();
                ArrayList arrayList3 = ygaVar3.i1[b2].a;
                long j5 = ygaVar3.V0;
                playlistTopicId3 = ygaVar3.getPlaylistTopicId();
                return x3.m0(arrayList3, n57Var, j5, true, null, playlistTopicId3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kh4(Object obj, Context context, ave aveVar, byte b) {
        super(0, aveVar, context);
        this.p0 = b;
        this.q0 = obj;
    }
}
