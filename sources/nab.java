// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class nab extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new nab());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        oab oabVar = (oab) view;
        ImageView imageView = oabVar.b;
        jo joVar = oabVar.a;
        int i = oabVar.c;
        int i2 = ykcVar.d;
        boolean z2 = i == i2;
        oabVar.c = i2;
        joVar.c(ykcVar.m, z2, true);
        p0c.t0(ykcVar.r ? p0c.i6 : p0c.A6);
        r1c.U(joVar, ykcVar.r ? p0c.i6 : p0c.A6, null);
        r1c.s(imageView, ykcVar.r ? p0c.i6 : p0c.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(ykcVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(a73.h);
        } else {
            imageView.setRotation(ykcVar.f ? 0.0f : 180.0f);
        }
        oabVar.d = z;
        oabVar.setWillNotDraw(!z);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new oab(context);
    }
}
