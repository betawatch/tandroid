// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jqa extends hoa {
    public final /* synthetic */ tsa m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jqa(tsa tsaVar, Context context, cyb cybVar) {
        super(0, cybVar, context);
        this.m0 = tsaVar;
    }

    @Override // hoa
    public final boolean d(db7 db7Var) {
        long playlistTopicId;
        tsa tsaVar = this.m0;
        isa[] isaVarArr = tsaVar.w1;
        if (db7.T4(db7Var.k) || db7Var.i4()) {
            boolean Q = MediaController.y().Q(db7Var);
            MediaController.y().q0(Q ? isaVarArr[4].a : null, false);
            return Q;
        }
        if (!db7Var.K3()) {
            return false;
        }
        MediaController y = MediaController.y();
        ArrayList arrayList = isaVarArr[4].a;
        long j = tsaVar.f1;
        playlistTopicId = tsaVar.getPlaylistTopicId();
        return y.m0(arrayList, db7Var, j, true, null, playlistTopicId);
    }
}
