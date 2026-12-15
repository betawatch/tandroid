// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz9 implements vd, wz7 {
    public final /* synthetic */ d0a a;

    public /* synthetic */ qz9(d0a d0aVar) {
        this.a = d0aVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        sv7.e().k(sv7.w2, new Object[0]);
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        vw5 g = pddVar.a.g(647);
        d0a d0aVar = this.a;
        d0aVar.R = g;
        d0aVar.f.requestLayout();
        return pdd.b;
    }
}
