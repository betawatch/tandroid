// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class v3b extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new v3b());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        w3b w3bVar = (w3b) view;
        ImageView imageView = w3bVar.b;
        hn hnVar = w3bVar.a;
        int i = w3bVar.c;
        int i2 = hdcVar.d;
        boolean z2 = i == i2;
        w3bVar.c = i2;
        hnVar.c(hdcVar.m, z2, true);
        etb.u0(hdcVar.r ? etb.o6 : etb.G6);
        cub.U(hnVar, hdcVar.r ? etb.o6 : etb.G6, null);
        cub.s(imageView, hdcVar.r ? etb.o6 : etb.G6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(hdcVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(q53.h);
        } else {
            imageView.setRotation(hdcVar.f ? 0.0f : 180.0f);
        }
        w3bVar.d = z;
        w3bVar.setWillNotDraw(!z);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new w3b(context);
    }
}
