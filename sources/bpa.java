// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bpa extends yma {
    public final /* synthetic */ kra m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bpa(kra kraVar, Context context, iwb iwbVar) {
        super(0, iwbVar, context);
        this.m0 = kraVar;
    }

    @Override // yma
    public final boolean d(pa7 pa7Var) {
        long playlistTopicId;
        kra kraVar = this.m0;
        zqa[] zqaVarArr = kraVar.w1;
        if (pa7.R4(pa7Var.k) || pa7Var.h4()) {
            boolean V = MediaController.z().V(pa7Var);
            MediaController.z().u0(V ? zqaVarArr[4].a : null, false);
            return V;
        }
        if (!pa7Var.J3()) {
            return false;
        }
        MediaController z = MediaController.z();
        ArrayList arrayList = zqaVarArr[4].a;
        long j = kraVar.f1;
        playlistTopicId = kraVar.getPlaylistTopicId();
        return z.q0(arrayList, pa7Var, j, true, null, playlistTopicId);
    }
}
