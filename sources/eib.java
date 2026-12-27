// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eib extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new eib());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        fib fibVar = (fib) view;
        ImageView imageView = fibVar.b;
        ip ipVar = fibVar.a;
        int i = fibVar.c;
        int i2 = lceVar.d;
        boolean z2 = i == i2;
        fibVar.c = i2;
        ipVar.c(lceVar.m, z2, true);
        ord.t0(lceVar.r ? ord.i6 : ord.A6);
        qsd.U(ipVar, lceVar.r ? ord.i6 : ord.A6, null);
        qsd.s(imageView, lceVar.r ? ord.i6 : ord.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(lceVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(d93.h);
        } else {
            imageView.setRotation(lceVar.f ? 0.0f : 180.0f);
        }
        fibVar.d = z;
        fibVar.setWillNotDraw(!z);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new fib(context);
    }
}
