// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qp4 extends wxa {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ to9 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp4(rp4 rp4Var, Context context) {
        super(1, null, context);
        this.p0 = (byte) 0;
        this.q0 = rp4Var;
    }

    @Override // wxa
    public final boolean d(fi7 fi7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.p0;
        to9 to9Var = this.q0;
        switch (b) {
            case 0:
                xp4 xp4Var = ((rp4) to9Var).w;
                if (fi7.d5(fi7Var.k) || fi7Var.s4()) {
                    boolean Q = MediaController.x().Q(fi7Var);
                    MediaController.x().q0(Q ? xp4Var.f : null, false);
                    return Q;
                }
                if (!fi7Var.U3()) {
                    return false;
                }
                String str = xp4Var.U;
                long j = xp4Var.I;
                long j2 = xp4Var.L;
                b27 b27Var = new b27(str, j, j2, j2, xp4Var.H);
                b27Var.g = xp4Var.R;
                b27Var.h = xp4Var.w;
                b27Var.f = xp4Var.S;
                b27Var.i = xp4Var.N;
                return MediaController.x().m0(xp4Var.f, fi7Var, 0L, true, b27Var, 0L);
            case 1:
                x0b x0bVar = (x0b) to9Var;
                if (fi7.d5(fi7Var.k) || fi7Var.s4()) {
                    boolean Q2 = MediaController.x().Q(fi7Var);
                    MediaController.x().q0(Q2 ? x0bVar.d : null, false);
                    if (fi7Var.s4()) {
                        MediaController.x().i0(false);
                    }
                    return Q2;
                }
                if (!fi7Var.U3()) {
                    return false;
                }
                MediaController x = MediaController.x();
                ArrayList arrayList = x0bVar.d;
                a2b a2bVar = x0bVar.w;
                long j3 = a2bVar.V0;
                playlistTopicId = a2bVar.getPlaylistTopicId();
                return x.m0(arrayList, fi7Var, j3, true, null, playlistTopicId);
            default:
                n1b n1bVar = (n1b) to9Var;
                byte b2 = n1bVar.d;
                a2b a2bVar2 = n1bVar.f;
                if (fi7.d5(fi7Var.k) || fi7Var.s4()) {
                    boolean Q3 = MediaController.x().Q(fi7Var);
                    MediaController.x().q0(Q3 ? a2bVar2.i1[b2].a : null, false);
                    return Q3;
                }
                if (!fi7Var.U3()) {
                    return false;
                }
                MediaController x2 = MediaController.x();
                ArrayList arrayList2 = a2bVar2.i1[b2].a;
                long j4 = a2bVar2.V0;
                playlistTopicId2 = a2bVar2.getPlaylistTopicId();
                return x2.m0(arrayList2, fi7Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qp4(to9 to9Var, Context context, h8c h8cVar, byte b) {
        super(0, h8cVar, context);
        this.p0 = b;
        this.q0 = to9Var;
    }
}
