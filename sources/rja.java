// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rja extends pha {
    public final /* synthetic */ zla m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rja(zla zlaVar, Context context) {
        super(context);
        this.m0 = zlaVar;
    }

    @Override // pha
    public final boolean d(s67 s67Var) {
        long playlistTopicId;
        zla zlaVar = this.m0;
        ola[] olaVarArr = zlaVar.w1;
        if (s67.Q4(s67Var.k) || s67Var.g4()) {
            boolean V = MediaController.z().V(s67Var);
            MediaController.z().u0(V ? olaVarArr[4].a : null, false);
            return V;
        }
        if (!s67Var.I3()) {
            return false;
        }
        MediaController z = MediaController.z();
        ArrayList arrayList = olaVarArr[4].a;
        long j = zlaVar.f1;
        playlistTopicId = zlaVar.getPlaylistTopicId();
        return z.q0(arrayList, s67Var, j, true, null, playlistTopicId);
    }
}
