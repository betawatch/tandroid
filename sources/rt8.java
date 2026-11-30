// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rt8 extends dia {
    public final /* synthetic */ st8 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt8(st8 st8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.U2 = st8Var;
    }

    @Override // dia
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            hl.e3(new er8(this, ik6Var, i, (byte) 14), 250L);
        }
    }
}
