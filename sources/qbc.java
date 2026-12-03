// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qbc extends n1a {
    public final /* synthetic */ bcc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qbc(bcc bccVar, Context context, stb stbVar) {
        super(context, 14.0f, stbVar);
        this.f = bccVar;
    }

    @Override // n1a
    public final void a(String str) {
        uab uabVar = this.f.w;
        tab tabVar = uabVar.T;
        int i = uabVar.c;
        if (uabVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(uabVar.O, true);
            uabVar.O = 0;
        }
        if (uabVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(uabVar.P, true);
            uabVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            uabVar.S = null;
            uabVar.G.clear();
            uabVar.J.clear();
            uabVar.F.clear();
            uabVar.e.b(false);
            uabVar.f();
        } else {
            uabVar.S = str.toLowerCase();
        }
        pl.r(tabVar);
        pl.f3(tabVar, 300L);
    }
}
