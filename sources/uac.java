// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uac extends v0a {
    public final /* synthetic */ fbc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uac(fbc fbcVar, Context context, ysb ysbVar) {
        super(context, 14.0f, ysbVar);
        this.f = fbcVar;
    }

    @Override // v0a
    public final void a(String str) {
        aab aabVar = this.f.w;
        z9b z9bVar = aabVar.T;
        int i = aabVar.c;
        if (aabVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(aabVar.O, true);
            aabVar.O = 0;
        }
        if (aabVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(aabVar.P, true);
            aabVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            aabVar.S = null;
            aabVar.G.clear();
            aabVar.J.clear();
            aabVar.F.clear();
            aabVar.e.b(false);
            aabVar.f();
        } else {
            aabVar.S = str.toLowerCase();
        }
        gl.r(z9bVar);
        gl.e3(z9bVar, 300L);
    }
}
