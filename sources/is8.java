// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class is8 extends xga {
    public final /* synthetic */ js8 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is8(js8 js8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.U2 = js8Var;
    }

    @Override // xga
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            gl.e3(new wp8(this, ej6Var, i, (byte) 13), 250L);
        }
    }
}
