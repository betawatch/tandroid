// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q2b extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new q2b());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        r2b r2bVar = (r2b) view;
        ImageView imageView = r2bVar.b;
        in inVar = r2bVar.a;
        int i = r2bVar.c;
        int i2 = accVar.d;
        boolean z2 = i == i2;
        r2bVar.c = i2;
        inVar.c(accVar.m, z2, true);
        xrb.u0(accVar.r ? xrb.o6 : xrb.G6);
        vsb.U(inVar, accVar.r ? xrb.o6 : xrb.G6, null);
        vsb.s(imageView, accVar.r ? xrb.o6 : xrb.G6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(accVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(v43.h);
        } else {
            imageView.setRotation(accVar.f ? 0.0f : 180.0f);
        }
        r2bVar.d = z;
        r2bVar.setWillNotDraw(!z);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new r2b(context);
    }
}
