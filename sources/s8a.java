// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s8a implements we, x78 {
    public final /* synthetic */ f9a a;

    public /* synthetic */ s8a(f9a f9aVar) {
        this.a = f9aVar;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        b36 g = rqdVar.a.g(647);
        f9a f9aVar = this.a;
        f9aVar.U = g;
        f9aVar.f.requestLayout();
        return rqd.b;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        j38.e().k(j38.w2, new Object[0]);
    }
}
