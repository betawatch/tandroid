// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lma extends kka {
    public final /* synthetic */ uoa m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lma(uoa uoaVar, Context context) {
        super(context);
        this.m0 = uoaVar;
    }

    @Override // kka
    public final boolean d(t87 t87Var) {
        long playlistTopicId;
        uoa uoaVar = this.m0;
        joa[] joaVarArr = uoaVar.w1;
        if (t87.Q4(t87Var.k) || t87Var.g4()) {
            boolean U = MediaController.y().U(t87Var);
            MediaController.y().t0(U ? joaVarArr[4].a : null, false);
            return U;
        }
        if (!t87Var.I3()) {
            return false;
        }
        MediaController y = MediaController.y();
        ArrayList arrayList = joaVarArr[4].a;
        long j = uoaVar.f1;
        playlistTopicId = uoaVar.getPlaylistTopicId();
        return y.p0(arrayList, t87Var, j, true, null, playlistTopicId);
    }
}
