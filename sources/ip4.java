// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ip4 extends nxa {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ no9 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip4(jp4 jp4Var, Context context) {
        super(1, null, context);
        this.p0 = (byte) 0;
        this.q0 = jp4Var;
    }

    @Override // nxa
    public final boolean d(vh7 vh7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.p0;
        no9 no9Var = this.q0;
        switch (b) {
            case 0:
                op4 op4Var = ((jp4) no9Var).w;
                if (vh7.d5(vh7Var.k) || vh7Var.s4()) {
                    boolean Q = MediaController.x().Q(vh7Var);
                    MediaController.x().q0(Q ? op4Var.f : null, false);
                    return Q;
                }
                if (!vh7Var.U3()) {
                    return false;
                }
                String str = op4Var.U;
                long j = op4Var.I;
                long j2 = op4Var.L;
                u17 u17Var = new u17(str, j, j2, j2, op4Var.H);
                u17Var.g = op4Var.R;
                u17Var.h = op4Var.w;
                u17Var.f = op4Var.S;
                u17Var.i = op4Var.N;
                return MediaController.x().m0(op4Var.f, vh7Var, 0L, true, u17Var, 0L);
            case 1:
                p0b p0bVar = (p0b) no9Var;
                if (vh7.d5(vh7Var.k) || vh7Var.s4()) {
                    boolean Q2 = MediaController.x().Q(vh7Var);
                    MediaController.x().q0(Q2 ? p0bVar.d : null, false);
                    if (vh7Var.s4()) {
                        MediaController.x().i0(false);
                    }
                    return Q2;
                }
                if (!vh7Var.U3()) {
                    return false;
                }
                MediaController x = MediaController.x();
                ArrayList arrayList = p0bVar.d;
                s1b s1bVar = p0bVar.w;
                long j3 = s1bVar.V0;
                playlistTopicId = s1bVar.getPlaylistTopicId();
                return x.m0(arrayList, vh7Var, j3, true, null, playlistTopicId);
            default:
                f1b f1bVar = (f1b) no9Var;
                byte b2 = f1bVar.d;
                s1b s1bVar2 = f1bVar.f;
                if (vh7.d5(vh7Var.k) || vh7Var.s4()) {
                    boolean Q3 = MediaController.x().Q(vh7Var);
                    MediaController.x().q0(Q3 ? s1bVar2.i1[b2].a : null, false);
                    return Q3;
                }
                if (!vh7Var.U3()) {
                    return false;
                }
                MediaController x2 = MediaController.x();
                ArrayList arrayList2 = s1bVar2.i1[b2].a;
                long j4 = s1bVar2.V0;
                playlistTopicId2 = s1bVar2.getPlaylistTopicId();
                return x2.m0(arrayList2, vh7Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ip4(no9 no9Var, Context context, krd krdVar, byte b) {
        super(0, krdVar, context);
        this.p0 = b;
        this.q0 = no9Var;
    }
}
