// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class kma extends ija {
    public final /* synthetic */ e Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kma(Context context, String str, String str2, ysb ysbVar, e eVar) {
        super(context, null, str, false, str2, false, ysbVar);
        this.Q2 = eVar;
    }

    @Override // ija
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        gl.e3(new q79(this.Q2, gl6Var, i, (byte) 8), 100L);
    }
}
