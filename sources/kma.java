// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kma extends jka {
    public final /* synthetic */ toa m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kma(toa toaVar, Context context) {
        super(context);
        this.m0 = toaVar;
    }

    @Override // jka
    public final boolean d(s87 s87Var) {
        long playlistTopicId;
        toa toaVar = this.m0;
        ioa[] ioaVarArr = toaVar.w1;
        if (s87.Q4(s87Var.k) || s87Var.g4()) {
            boolean U = MediaController.y().U(s87Var);
            MediaController.y().t0(U ? ioaVarArr[4].a : null, false);
            return U;
        }
        if (!s87Var.I3()) {
            return false;
        }
        MediaController y = MediaController.y();
        ArrayList arrayList = ioaVarArr[4].a;
        long j = toaVar.f1;
        playlistTopicId = toaVar.getPlaylistTopicId();
        return y.p0(arrayList, s87Var, j, true, null, playlistTopicId);
    }
}
