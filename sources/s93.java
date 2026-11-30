// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s93 extends xga {
    public final /* synthetic */ t93 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s93(t93 t93Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.U2 = t93Var;
    }

    @Override // xga
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            gl.e3(new kv2(this, ej6Var, i), 250L);
        }
    }
}
