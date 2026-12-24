// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k1a extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new k1a());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        l1a l1aVar = (l1a) view;
        l1aVar.set((TL_iv.RichMessage) htcVar.H);
        l1aVar.setTranslationLoading(htcVar.e);
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d && htcVar.H == htcVar2.H && htcVar.e == htcVar2.e;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        l1a l1aVar = new l1a(i, h8cVar, context);
        l1aVar.setPadding(cn.M(20.0f), 0, cn.M(20.0f), cn.M(16.0f));
        return l1aVar;
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d;
    }
}
