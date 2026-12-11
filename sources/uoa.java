// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uoa extends rma {
    public final /* synthetic */ era m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uoa(era eraVar, Context context, ewb ewbVar) {
        super(0, ewbVar, context);
        this.m0 = eraVar;
    }

    @Override // rma
    public final boolean d(ca7 ca7Var) {
        long playlistTopicId;
        era eraVar = this.m0;
        tqa[] tqaVarArr = eraVar.w1;
        if (ca7.R4(ca7Var.k) || ca7Var.h4()) {
            boolean R = MediaController.y().R(ca7Var);
            MediaController.y().r0(R ? tqaVarArr[4].a : null, false);
            return R;
        }
        if (!ca7Var.J3()) {
            return false;
        }
        MediaController y = MediaController.y();
        ArrayList arrayList = tqaVarArr[4].a;
        long j = eraVar.f1;
        playlistTopicId = eraVar.getPlaylistTopicId();
        return y.n0(arrayList, ca7Var, j, true, null, playlistTopicId);
    }
}
