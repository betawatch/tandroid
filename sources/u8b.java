// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class u8b extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new u8b());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        v8b v8bVar = (v8b) view;
        ImageView imageView = v8bVar.b;
        jo joVar = v8bVar.a;
        int i = v8bVar.c;
        int i2 = kicVar.d;
        boolean z2 = i == i2;
        v8bVar.c = i2;
        joVar.c(kicVar.m, z2, true);
        gyb.t0(kicVar.r ? gyb.i6 : gyb.A6);
        izb.U(joVar, kicVar.r ? gyb.i6 : gyb.A6, null);
        izb.s(imageView, kicVar.r ? gyb.i6 : gyb.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(kicVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(f73.h);
        } else {
            imageView.setRotation(kicVar.f ? 0.0f : 180.0f);
        }
        v8bVar.d = z;
        v8bVar.setWillNotDraw(!z);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new v8b(context);
    }
}
