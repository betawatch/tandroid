// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz9 implements vd, yz7 {
    public final /* synthetic */ f0a a;

    public /* synthetic */ sz9(f0a f0aVar) {
        this.a = f0aVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        uv7.e().k(uv7.w2, new Object[0]);
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        xw5 g = rddVar.a.g(647);
        f0a f0aVar = this.a;
        f0aVar.R = g;
        f0aVar.f.requestLayout();
        return rdd.b;
    }
}
