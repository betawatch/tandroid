// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kib extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new kib());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        lib libVar = (lib) view;
        ImageView imageView = libVar.b;
        kp kpVar = libVar.a;
        int i = libVar.c;
        int i2 = htcVar.d;
        boolean z2 = i == i2;
        libVar.c = i2;
        kpVar.c(htcVar.m, z2, true);
        l8c.t0(htcVar.r ? l8c.i6 : l8c.A6);
        n9c.U(kpVar, htcVar.r ? l8c.i6 : l8c.A6, null);
        n9c.s(imageView, htcVar.r ? l8c.i6 : l8c.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(htcVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(m93.h);
        } else {
            imageView.setRotation(htcVar.f ? 0.0f : 180.0f);
        }
        libVar.d = z;
        libVar.setWillNotDraw(!z);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new lib(context);
    }
}
