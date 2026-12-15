// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class r8b extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new r8b());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        s8b s8bVar = (s8b) view;
        ImageView imageView = s8bVar.b;
        jo joVar = s8bVar.a;
        int i = s8bVar.c;
        int i2 = iicVar.d;
        boolean z2 = i == i2;
        s8bVar.c = i2;
        joVar.c(iicVar.m, z2, true);
        eyb.t0(iicVar.r ? eyb.i6 : eyb.A6);
        gzb.U(joVar, iicVar.r ? eyb.i6 : eyb.A6, null);
        gzb.s(imageView, iicVar.r ? eyb.i6 : eyb.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(iicVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(f73.h);
        } else {
            imageView.setRotation(iicVar.f ? 0.0f : 180.0f);
        }
        s8bVar.d = z;
        s8bVar.setWillNotDraw(!z);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new s8b(context);
    }
}
