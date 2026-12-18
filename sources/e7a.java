// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e7a implements wd, i68 {
    public final /* synthetic */ r7a a;

    public /* synthetic */ e7a(r7a r7aVar) {
        this.a = r7aVar;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        u16 g = codVar.a.g(647);
        r7a r7aVar = this.a;
        r7aVar.U = g;
        r7aVar.f.requestLayout();
        return cod.b;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        v18.e().k(v18.w2, new Object[0]);
    }
}
