// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gya extends fwa {
    public final /* synthetic */ m0b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gya(m0b m0bVar, Context context, f6c f6cVar) {
        super(0, f6cVar, context);
        this.p0 = m0bVar;
    }

    @Override // fwa
    public final boolean d(ug7 ug7Var) {
        long playlistTopicId;
        m0b m0bVar = this.p0;
        b0b[] b0bVarArr = m0bVar.g1;
        if (ug7.W4(ug7Var.k) || ug7Var.l4()) {
            boolean Q = MediaController.x().Q(ug7Var);
            MediaController.x().q0(Q ? b0bVarArr[4].a : null, false);
            return Q;
        }
        if (!ug7Var.N3()) {
            return false;
        }
        MediaController x = MediaController.x();
        ArrayList arrayList = b0bVarArr[4].a;
        long j = m0bVar.T0;
        playlistTopicId = m0bVar.getPlaylistTopicId();
        return x.m0(arrayList, ug7Var, j, true, null, playlistTopicId);
    }
}
