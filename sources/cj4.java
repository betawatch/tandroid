// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cj4 extends mia {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ Object q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj4(dj4 dj4Var, Context context) {
        super(1, null, context);
        this.p0 = (byte) 0;
        this.q0 = dj4Var;
    }

    @Override // mia
    public final boolean d(z77 z77Var) {
        long playlistTopicId;
        long playlistTopicId2;
        long playlistTopicId3;
        byte b = this.p0;
        Object obj = this.q0;
        switch (b) {
            case 0:
                hj4 hj4Var = ((dj4) obj).w;
                if (z77.f5(z77Var.k) || z77Var.u4()) {
                    boolean Q = MediaController.x().Q(z77Var);
                    MediaController.x().q0(Q ? hj4Var.f : null, false);
                    return Q;
                }
                if (!z77Var.W3()) {
                    return false;
                }
                String str = hj4Var.U;
                long j = hj4Var.I;
                long j2 = hj4Var.L;
                es6 es6Var = new es6(str, j, j2, j2, hj4Var.H);
                es6Var.g = hj4Var.R;
                es6Var.h = hj4Var.w;
                es6Var.f = hj4Var.S;
                es6Var.i = hj4Var.N;
                return MediaController.x().m0(hj4Var.f, z77Var, 0L, true, es6Var, 0L);
            case 1:
                tla tlaVar = (tla) obj;
                kla[] klaVarArr = tlaVar.i1;
                if (z77.f5(z77Var.k) || z77Var.u4()) {
                    boolean Q2 = MediaController.x().Q(z77Var);
                    MediaController.x().q0(Q2 ? klaVarArr[4].a : null, false);
                    return Q2;
                }
                if (!z77Var.W3()) {
                    return false;
                }
                MediaController x = MediaController.x();
                ArrayList arrayList = klaVarArr[4].a;
                long j3 = tlaVar.V0;
                playlistTopicId = tlaVar.getPlaylistTopicId();
                return x.m0(arrayList, z77Var, j3, true, null, playlistTopicId);
            case 2:
                xka xkaVar = (xka) obj;
                if (z77.f5(z77Var.k) || z77Var.u4()) {
                    boolean Q3 = MediaController.x().Q(z77Var);
                    MediaController.x().q0(Q3 ? xkaVar.d : null, false);
                    if (z77Var.u4()) {
                        MediaController.x().i0(false);
                    }
                    return Q3;
                }
                if (!z77Var.W3()) {
                    return false;
                }
                MediaController x2 = MediaController.x();
                ArrayList arrayList2 = xkaVar.d;
                tla tlaVar2 = xkaVar.w;
                long j4 = tlaVar2.V0;
                playlistTopicId2 = tlaVar2.getPlaylistTopicId();
                return x2.m0(arrayList2, z77Var, j4, true, null, playlistTopicId2);
            default:
                ila ilaVar = (ila) obj;
                byte b2 = ilaVar.d;
                tla tlaVar3 = ilaVar.f;
                if (z77.f5(z77Var.k) || z77Var.u4()) {
                    boolean Q4 = MediaController.x().Q(z77Var);
                    MediaController.x().q0(Q4 ? tlaVar3.i1[b2].a : null, false);
                    return Q4;
                }
                if (!z77Var.W3()) {
                    return false;
                }
                MediaController x3 = MediaController.x();
                ArrayList arrayList3 = tlaVar3.i1[b2].a;
                long j5 = tlaVar3.V0;
                playlistTopicId3 = tlaVar3.getPlaylistTopicId();
                return x3.m0(arrayList3, z77Var, j5, true, null, playlistTopicId3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj4(Object obj, Context context, wue wueVar, byte b) {
        super(0, wueVar, context);
        this.p0 = b;
        this.q0 = obj;
    }
}
