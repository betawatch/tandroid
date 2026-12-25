// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class s7a implements we, a78 {
    public final /* synthetic */ f8a a;

    public /* synthetic */ s7a(f8a f8aVar) {
        this.a = f8aVar;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        v28.e().k(v28.w2, new Object[0]);
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        x26 g = ipdVar.a.g(647);
        f8a f8aVar = this.a;
        f8aVar.U = g;
        f8aVar.f.requestLayout();
        return ipd.b;
    }
}
