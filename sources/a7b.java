// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a7b extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new a7b());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        b7b b7bVar = (b7b) view;
        ImageView imageView = b7bVar.b;
        vo voVar = b7bVar.a;
        int i = b7bVar.c;
        int i2 = d3fVar.d;
        boolean z2 = i == i2;
        b7bVar.c = i2;
        voVar.c(d3fVar.m, z2, true);
        aje.t0(d3fVar.r ? aje.i6 : aje.A6);
        cke.U(voVar, d3fVar.r ? aje.i6 : aje.A6, null);
        cke.s(imageView, d3fVar.r ? aje.i6 : aje.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(d3fVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(h63.h);
        } else {
            imageView.setRotation(d3fVar.f ? 0.0f : 180.0f);
        }
        b7bVar.d = z;
        b7bVar.setWillNotDraw(!z);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new b7b(context);
    }
}
