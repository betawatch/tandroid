// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l1a implements vd, l18 {
    public final /* synthetic */ y1a a;

    public /* synthetic */ l1a(y1a y1aVar) {
        this.a = y1aVar;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        hx5 g = bhdVar.a.g(647);
        y1a y1aVar = this.a;
        y1aVar.R = g;
        y1aVar.f.requestLayout();
        return bhd.b;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        xw7.e().k(xw7.w2, new Object[0]);
    }
}
