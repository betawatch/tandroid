// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b7b extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new b7b());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        c7b c7bVar = (c7b) view;
        ImageView imageView = c7bVar.b;
        io ioVar = c7bVar.a;
        int i = c7bVar.c;
        int i2 = ggcVar.d;
        boolean z2 = i == i2;
        c7bVar.c = i2;
        ioVar.c(ggcVar.m, z2, true);
        jwb.v0(ggcVar.r ? jwb.o6 : jwb.G6);
        hxb.U(ioVar, ggcVar.r ? jwb.o6 : jwb.G6, null);
        hxb.s(imageView, ggcVar.r ? jwb.o6 : jwb.G6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(ggcVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(r63.h);
        } else {
            imageView.setRotation(ggcVar.f ? 0.0f : 180.0f);
        }
        c7bVar.d = z;
        c7bVar.setWillNotDraw(!z);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new c7b(context);
    }
}
