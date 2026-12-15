// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bgc extends a5a {
    public final /* synthetic */ mgc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgc(mgc mgcVar, Context context, ayb aybVar) {
        super(context, 14.0f, aybVar);
        this.f = mgcVar;
    }

    @Override // a5a
    public final void a(String str) {
        yeb yebVar = this.f.w;
        xeb xebVar = yebVar.T;
        int i = yebVar.c;
        if (yebVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(yebVar.O, true);
            yebVar.O = 0;
        }
        if (yebVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(yebVar.P, true);
            yebVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            yebVar.S = null;
            yebVar.G.clear();
            yebVar.J.clear();
            yebVar.F.clear();
            yebVar.e.b(false);
            yebVar.f();
        } else {
            yebVar.S = str.toLowerCase();
        }
        bm.r(xebVar);
        bm.g3(xebVar, 300L);
    }
}
