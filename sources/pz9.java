// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz9 implements vd, vz7 {
    public final /* synthetic */ c0a a;

    public /* synthetic */ pz9(c0a c0aVar) {
        this.a = c0aVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        rv7.e().k(rv7.w2, new Object[0]);
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        uw5 g = nddVar.a.g(647);
        c0a c0aVar = this.a;
        c0aVar.R = g;
        c0aVar.f.requestLayout();
        return ndd.b;
    }
}
