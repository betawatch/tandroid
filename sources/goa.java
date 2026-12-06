// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class goa extends cma {
    public final /* synthetic */ oqa m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public goa(oqa oqaVar, Context context, nvb nvbVar) {
        super(0, nvbVar, context);
        this.m0 = oqaVar;
    }

    @Override // cma
    public final boolean d(k97 k97Var) {
        long playlistTopicId;
        oqa oqaVar = this.m0;
        dqa[] dqaVarArr = oqaVar.w1;
        if (k97.R4(k97Var.k) || k97Var.h4()) {
            boolean V = MediaController.z().V(k97Var);
            MediaController.z().u0(V ? dqaVarArr[4].a : null, false);
            return V;
        }
        if (!k97Var.J3()) {
            return false;
        }
        MediaController z = MediaController.z();
        ArrayList arrayList = dqaVarArr[4].a;
        long j = oqaVar.f1;
        playlistTopicId = oqaVar.getPlaylistTopicId();
        return z.q0(arrayList, k97Var, j, true, null, playlistTopicId);
    }
}
