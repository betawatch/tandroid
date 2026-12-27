// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m7a implements ve, v68 {
    public final /* synthetic */ z7a a;

    public /* synthetic */ m7a(z7a z7aVar) {
        this.a = z7aVar;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        r26 g = h8fVar.a.g(647);
        z7a z7aVar = this.a;
        z7aVar.U = g;
        z7aVar.f.requestLayout();
        return h8f.b;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        q28.e().k(q28.w2, new Object[0]);
    }
}
