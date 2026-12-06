// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux9 implements td, by7 {
    public final /* synthetic */ hy9 a;

    public /* synthetic */ ux9(hy9 hy9Var) {
        this.a = hy9Var;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        yt7.e().k(yt7.w2, new Object[0]);
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        uu5 g = zadVar.a.g(647);
        hy9 hy9Var = this.a;
        hy9Var.R = g;
        hy9Var.f.requestLayout();
        return zad.b;
    }
}
