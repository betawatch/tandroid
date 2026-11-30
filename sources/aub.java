// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class aub extends dia {
    public final /* synthetic */ cub U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aub(cub cubVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.U2 = cubVar;
    }

    @Override // dia
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = ik6Var.m();
            nub nubVar = this.U2.a;
            if (m == 1) {
                nubVar.n0.m(((TLRPC.Dialog) ik6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                nubVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(ik6Var.m()), null, null);
            }
        }
    }
}
