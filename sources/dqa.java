// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dqa extends boa {
    public final /* synthetic */ nsa m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqa(nsa nsaVar, Context context, rxb rxbVar) {
        super(0, rxbVar, context);
        this.m0 = nsaVar;
    }

    @Override // boa
    public final boolean d(xa7 xa7Var) {
        long playlistTopicId;
        nsa nsaVar = this.m0;
        csa[] csaVarArr = nsaVar.w1;
        if (xa7.T4(xa7Var.k) || xa7Var.i4()) {
            boolean Q = MediaController.y().Q(xa7Var);
            MediaController.y().q0(Q ? csaVarArr[4].a : null, false);
            return Q;
        }
        if (!xa7Var.K3()) {
            return false;
        }
        MediaController y = MediaController.y();
        ArrayList arrayList = csaVarArr[4].a;
        long j = nsaVar.f1;
        playlistTopicId = nsaVar.getPlaylistTopicId();
        return y.m0(arrayList, xa7Var, j, true, null, playlistTopicId);
    }
}
