// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fhb extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new fhb());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ghb ghbVar = (ghb) view;
        ImageView imageView = ghbVar.b;
        ip ipVar = ghbVar.a;
        int i = ghbVar.c;
        int i2 = zaeVar.d;
        boolean z2 = i == i2;
        ghbVar.c = i2;
        ipVar.c(zaeVar.m, z2, true);
        fqd.t0(zaeVar.r ? fqd.i6 : fqd.A6);
        hrd.U(ipVar, zaeVar.r ? fqd.i6 : fqd.A6, null);
        hrd.s(imageView, zaeVar.r ? fqd.i6 : fqd.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(zaeVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(c93.h);
        } else {
            imageView.setRotation(zaeVar.f ? 0.0f : 180.0f);
        }
        ghbVar.d = z;
        ghbVar.setWillNotDraw(!z);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new ghb(context);
    }
}
