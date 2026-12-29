// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class t0a implements re, t18 {
    public final /* synthetic */ d1a a;

    public /* synthetic */ t0a(d1a d1aVar) {
        this.a = d1aVar;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        ex7.e().k(ex7.w2, new Object[0]);
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        ex5 g = b4gVar.a.g(647);
        d1a d1aVar = this.a;
        d1aVar.U = g;
        d1aVar.f.requestLayout();
        return b4g.b;
    }
}
