// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jb3 extends zja {
    public final /* synthetic */ kb3 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb3(kb3 kb3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = kb3Var;
    }

    @Override // zja
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            pl.f3(new zw2(this, bm6Var, i), 250L);
        }
    }
}
