// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l8a implements ve, s78 {
    public final /* synthetic */ y8a a;

    public /* synthetic */ l8a(y8a y8aVar) {
        this.a = y8aVar;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        t26 g = w9fVar.a.g(647);
        y8a y8aVar = this.a;
        y8aVar.U = g;
        y8aVar.f.requestLayout();
        return w9f.b;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        e38.e().k(e38.w2, new Object[0]);
    }
}
