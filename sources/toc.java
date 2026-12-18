// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class toc extends tca {
    public final /* synthetic */ epc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public toc(epc epcVar, Context context, f6c f6cVar) {
        super(context, 14.0f, f6cVar);
        this.f = epcVar;
    }

    @Override // tca
    public final void a(String str) {
        smb smbVar = this.f.w;
        rmb rmbVar = smbVar.W;
        int i = smbVar.c;
        if (smbVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(smbVar.R, true);
            smbVar.R = 0;
        }
        if (smbVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(smbVar.S, true);
            smbVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            smbVar.V = null;
            smbVar.J.clear();
            smbVar.M.clear();
            smbVar.I.clear();
            smbVar.e.b(false);
            smbVar.f();
        } else {
            smbVar.V = str.toLowerCase();
        }
        cm.r(rmbVar);
        cm.g3(rmbVar, 300L);
    }
}
