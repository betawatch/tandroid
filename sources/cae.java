// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cae extends aea {
    public final /* synthetic */ nae f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cae(nae naeVar, Context context, krd krdVar) {
        super(context, 14.0f, krdVar);
        this.f = naeVar;
    }

    @Override // aea
    public final void a(String str) {
        iob iobVar = this.f.w;
        hob hobVar = iobVar.W;
        int i = iobVar.c;
        if (iobVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(iobVar.R, true);
            iobVar.R = 0;
        }
        if (iobVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(iobVar.S, true);
            iobVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            iobVar.V = null;
            iobVar.J.clear();
            iobVar.M.clear();
            iobVar.I.clear();
            iobVar.e.b(false);
            iobVar.f();
        } else {
            iobVar.V = str.toLowerCase();
        }
        an.r(hobVar);
        an.i3(hobVar, 300L);
    }
}
