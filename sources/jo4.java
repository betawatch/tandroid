// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jo4 extends fwa {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ an9 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo4(ko4 ko4Var, Context context) {
        super(1, null, context);
        this.p0 = (byte) 0;
        this.q0 = ko4Var;
    }

    @Override // fwa
    public final boolean d(ug7 ug7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.p0;
        an9 an9Var = this.q0;
        switch (b) {
            case 0:
                po4 po4Var = ((ko4) an9Var).w;
                if (ug7.W4(ug7Var.k) || ug7Var.l4()) {
                    boolean Q = MediaController.x().Q(ug7Var);
                    MediaController.x().q0(Q ? po4Var.f : null, false);
                    return Q;
                }
                if (!ug7Var.N3()) {
                    return false;
                }
                String str = po4Var.U;
                long j = po4Var.I;
                long j2 = po4Var.L;
                q07 q07Var = new q07(str, j, j2, j2, po4Var.H);
                q07Var.g = po4Var.R;
                q07Var.h = po4Var.w;
                q07Var.f = po4Var.S;
                q07Var.i = po4Var.N;
                return MediaController.x().m0(po4Var.f, ug7Var, 0L, true, q07Var, 0L);
            case 1:
                iza izaVar = (iza) an9Var;
                if (ug7.W4(ug7Var.k) || ug7Var.l4()) {
                    boolean Q2 = MediaController.x().Q(ug7Var);
                    MediaController.x().q0(Q2 ? izaVar.d : null, false);
                    if (ug7Var.l4()) {
                        MediaController.x().i0(false);
                    }
                    return Q2;
                }
                if (!ug7Var.N3()) {
                    return false;
                }
                MediaController x = MediaController.x();
                ArrayList arrayList = izaVar.d;
                m0b m0bVar = izaVar.w;
                long j3 = m0bVar.T0;
                playlistTopicId = m0bVar.getPlaylistTopicId();
                return x.m0(arrayList, ug7Var, j3, true, null, playlistTopicId);
            default:
                zza zzaVar = (zza) an9Var;
                byte b2 = zzaVar.d;
                m0b m0bVar2 = zzaVar.f;
                if (ug7.W4(ug7Var.k) || ug7Var.l4()) {
                    boolean Q3 = MediaController.x().Q(ug7Var);
                    MediaController.x().q0(Q3 ? m0bVar2.g1[b2].a : null, false);
                    return Q3;
                }
                if (!ug7Var.N3()) {
                    return false;
                }
                MediaController x2 = MediaController.x();
                ArrayList arrayList2 = m0bVar2.g1[b2].a;
                long j4 = m0bVar2.T0;
                playlistTopicId2 = m0bVar2.getPlaylistTopicId();
                return x2.m0(arrayList2, ug7Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jo4(an9 an9Var, Context context, f6c f6cVar, byte b) {
        super(0, f6cVar, context);
        this.p0 = b;
        this.q0 = an9Var;
    }
}
