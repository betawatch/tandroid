// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mv8 extends zja {
    public final /* synthetic */ nv8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv8(nv8 nv8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = nv8Var;
    }

    @Override // zja
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            ol.e3(new ns8(this, am6Var, i, (byte) 15), 250L);
        }
    }
}
