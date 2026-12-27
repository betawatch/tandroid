// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oza extends nxa {
    public final /* synthetic */ s1b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oza(s1b s1bVar, Context context, krd krdVar) {
        super(0, krdVar, context);
        this.p0 = s1bVar;
    }

    @Override // nxa
    public final boolean d(vh7 vh7Var) {
        long playlistTopicId;
        s1b s1bVar = this.p0;
        h1b[] h1bVarArr = s1bVar.i1;
        if (vh7.d5(vh7Var.k) || vh7Var.s4()) {
            boolean Q = MediaController.x().Q(vh7Var);
            MediaController.x().q0(Q ? h1bVarArr[4].a : null, false);
            return Q;
        }
        if (!vh7Var.U3()) {
            return false;
        }
        MediaController x = MediaController.x();
        ArrayList arrayList = h1bVarArr[4].a;
        long j = s1bVar.V0;
        playlistTopicId = s1bVar.getPlaylistTopicId();
        return x.m0(arrayList, vh7Var, j, true, null, playlistTopicId);
    }
}
