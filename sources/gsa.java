// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gsa extends fqa {
    public final /* synthetic */ kua m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gsa(kua kuaVar, Context context, k0c k0cVar) {
        super(0, k0cVar, context);
        this.m0 = kuaVar;
    }

    @Override // fqa
    public final boolean d(fc7 fc7Var) {
        long playlistTopicId;
        kua kuaVar = this.m0;
        zta[] ztaVarArr = kuaVar.f1;
        if (fc7.b5(fc7Var.k) || fc7Var.q4()) {
            boolean Q = MediaController.y().Q(fc7Var);
            MediaController.y().q0(Q ? ztaVarArr[4].a : null, false);
            return Q;
        }
        if (!fc7Var.S3()) {
            return false;
        }
        MediaController y = MediaController.y();
        ArrayList arrayList = ztaVarArr[4].a;
        long j = kuaVar.S0;
        playlistTopicId = kuaVar.getPlaylistTopicId();
        return y.m0(arrayList, fc7Var, j, true, null, playlistTopicId);
    }
}
