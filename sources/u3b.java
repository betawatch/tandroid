// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u3b extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new u3b());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        v3b v3bVar = (v3b) view;
        ImageView imageView = v3bVar.b;
        hn hnVar = v3bVar.a;
        int i = v3bVar.c;
        int i2 = fdcVar.d;
        boolean z2 = i == i2;
        v3bVar.c = i2;
        hnVar.c(fdcVar.m, z2, true);
        ctb.u0(fdcVar.r ? ctb.o6 : ctb.G6);
        aub.U(hnVar, fdcVar.r ? ctb.o6 : ctb.G6, null);
        aub.s(imageView, fdcVar.r ? ctb.o6 : ctb.G6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(fdcVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(q53.h);
        } else {
            imageView.setRotation(fdcVar.f ? 0.0f : 180.0f);
        }
        v3bVar.d = z;
        v3bVar.setWillNotDraw(!z);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new v3b(context);
    }
}
