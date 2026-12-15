// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hqa extends foa {
    public final /* synthetic */ rsa m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hqa(rsa rsaVar, Context context, ayb aybVar) {
        super(0, aybVar, context);
        this.m0 = rsaVar;
    }

    @Override // foa
    public final boolean d(bb7 bb7Var) {
        long playlistTopicId;
        rsa rsaVar = this.m0;
        gsa[] gsaVarArr = rsaVar.w1;
        if (bb7.T4(bb7Var.k) || bb7Var.i4()) {
            boolean Q = MediaController.y().Q(bb7Var);
            MediaController.y().q0(Q ? gsaVarArr[4].a : null, false);
            return Q;
        }
        if (!bb7Var.K3()) {
            return false;
        }
        MediaController y = MediaController.y();
        ArrayList arrayList = gsaVarArr[4].a;
        long j = rsaVar.f1;
        playlistTopicId = rsaVar.getPlaylistTopicId();
        return y.m0(arrayList, bb7Var, j, true, null, playlistTopicId);
    }
}
