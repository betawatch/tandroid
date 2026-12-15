// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dz8 extends una {
    public final /* synthetic */ ez8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz8(ez8 ez8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = ez8Var;
    }

    @Override // una
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new fl8(this, uo6Var, i), 250L);
        }
    }
}
