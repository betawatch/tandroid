// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lv8 extends yja {
    public final /* synthetic */ mv8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv8(mv8 mv8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = mv8Var;
    }

    @Override // yja
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            ol.e3(new ms8(this, zl6Var, i, (byte) 15), 250L);
        }
    }
}
