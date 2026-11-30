// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kja extends iha {
    public final /* synthetic */ sla m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kja(sla slaVar, Context context) {
        super(context);
        this.m0 = slaVar;
    }

    @Override // iha
    public final boolean d(y57 y57Var) {
        long playlistTopicId;
        sla slaVar = this.m0;
        hla[] hlaVarArr = slaVar.w1;
        if (y57.Q4(y57Var.k) || y57Var.g4()) {
            boolean W = MediaController.z().W(y57Var);
            MediaController.z().v0(W ? hlaVarArr[4].a : null, false);
            return W;
        }
        if (!y57Var.I3()) {
            return false;
        }
        MediaController z = MediaController.z();
        ArrayList arrayList = hlaVarArr[4].a;
        long j = slaVar.f1;
        playlistTopicId = slaVar.getPlaylistTopicId();
        return z.r0(arrayList, y57Var, j, true, null, playlistTopicId);
    }
}
