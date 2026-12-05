// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class una extends qla {
    public final /* synthetic */ bqa m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public una(bqa bqaVar, Context context) {
        super(context);
        this.m0 = bqaVar;
    }

    @Override // qla
    public final boolean d(e97 e97Var) {
        long playlistTopicId;
        bqa bqaVar = this.m0;
        qpa[] qpaVarArr = bqaVar.w1;
        if (e97.R4(e97Var.k) || e97Var.h4()) {
            boolean V = MediaController.z().V(e97Var);
            MediaController.z().u0(V ? qpaVarArr[4].a : null, false);
            return V;
        }
        if (!e97Var.J3()) {
            return false;
        }
        MediaController z = MediaController.z();
        ArrayList arrayList = qpaVarArr[4].a;
        long j = bqaVar.f1;
        playlistTopicId = bqaVar.getPlaylistTopicId();
        return z.q0(arrayList, e97Var, j, true, null, playlistTopicId);
    }
}
