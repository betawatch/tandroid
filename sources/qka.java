// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qka extends oia {
    public final /* synthetic */ yma m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qka(yma ymaVar, Context context) {
        super(context);
        this.m0 = ymaVar;
    }

    @Override // oia
    public final boolean d(a77 a77Var) {
        long playlistTopicId;
        yma ymaVar = this.m0;
        nma[] nmaVarArr = ymaVar.w1;
        if (a77.Q4(a77Var.k) || a77Var.g4()) {
            boolean V = MediaController.z().V(a77Var);
            MediaController.z().u0(V ? nmaVarArr[4].a : null, false);
            return V;
        }
        if (!a77Var.I3()) {
            return false;
        }
        MediaController z = MediaController.z();
        ArrayList arrayList = nmaVarArr[4].a;
        long j = ymaVar.f1;
        playlistTopicId = ymaVar.getPlaylistTopicId();
        return z.q0(arrayList, a77Var, j, true, null, playlistTopicId);
    }
}
