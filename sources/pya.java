// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pya extends nwa {
    public final /* synthetic */ t0b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pya(t0b t0bVar, Context context, bqd bqdVar) {
        super(0, bqdVar, context);
        this.p0 = t0bVar;
    }

    @Override // nwa
    public final boolean d(hh7 hh7Var) {
        long playlistTopicId;
        t0b t0bVar = this.p0;
        i0b[] i0bVarArr = t0bVar.i1;
        if (hh7.d5(hh7Var.k) || hh7Var.s4()) {
            boolean Q = MediaController.x().Q(hh7Var);
            MediaController.x().q0(Q ? i0bVarArr[4].a : null, false);
            return Q;
        }
        if (!hh7Var.U3()) {
            return false;
        }
        MediaController x = MediaController.x();
        ArrayList arrayList = i0bVarArr[4].a;
        long j = t0bVar.V0;
        playlistTopicId = t0bVar.getPlaylistTopicId();
        return x.m0(arrayList, hh7Var, j, true, null, playlistTopicId);
    }
}
