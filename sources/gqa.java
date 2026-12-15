// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gqa extends eoa {
    public final /* synthetic */ qsa m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gqa(qsa qsaVar, Context context, yxb yxbVar) {
        super(0, yxbVar, context);
        this.m0 = qsaVar;
    }

    @Override // eoa
    public final boolean d(ab7 ab7Var) {
        long playlistTopicId;
        qsa qsaVar = this.m0;
        fsa[] fsaVarArr = qsaVar.w1;
        if (ab7.T4(ab7Var.k) || ab7Var.i4()) {
            boolean Q = MediaController.y().Q(ab7Var);
            MediaController.y().q0(Q ? fsaVarArr[4].a : null, false);
            return Q;
        }
        if (!ab7Var.K3()) {
            return false;
        }
        MediaController y = MediaController.y();
        ArrayList arrayList = fsaVarArr[4].a;
        long j = qsaVar.f1;
        playlistTopicId = qsaVar.getPlaylistTopicId();
        return y.m0(arrayList, ab7Var, j, true, null, playlistTopicId);
    }
}
