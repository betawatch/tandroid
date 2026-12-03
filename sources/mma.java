// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class mma extends kka {
    public final /* synthetic */ uoa m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mma(uoa uoaVar, Context context) {
        super(context);
        this.m0 = uoaVar;
    }

    @Override // kka
    public final boolean d(u87 u87Var) {
        long playlistTopicId;
        uoa uoaVar = this.m0;
        joa[] joaVarArr = uoaVar.w1;
        if (u87.R4(u87Var.k) || u87Var.h4()) {
            boolean V = MediaController.z().V(u87Var);
            MediaController.z().u0(V ? joaVarArr[4].a : null, false);
            return V;
        }
        if (!u87Var.J3()) {
            return false;
        }
        MediaController z = MediaController.z();
        ArrayList arrayList = joaVarArr[4].a;
        long j = uoaVar.f1;
        playlistTopicId = uoaVar.getPlaylistTopicId();
        return z.q0(arrayList, u87Var, j, true, null, playlistTopicId);
    }
}
