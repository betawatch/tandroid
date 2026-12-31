// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v1b extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new v1b());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        w1b w1bVar = (w1b) view;
        ImageView imageView = w1bVar.b;
        xo xoVar = w1bVar.a;
        int i = w1bVar.c;
        int i2 = affVar.d;
        boolean z2 = i == i2;
        w1bVar.c = i2;
        xoVar.c(affVar.m, z2, true);
        ave.t0(affVar.r ? ave.i6 : ave.A6);
        bwe.U(xoVar, affVar.r ? ave.i6 : ave.A6, null);
        bwe.s(imageView, affVar.r ? ave.i6 : ave.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(affVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(t43.h);
        } else {
            imageView.setRotation(affVar.f ? 0.0f : 180.0f);
        }
        w1bVar.d = z;
        w1bVar.setWillNotDraw(!z);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new w1b(context);
    }
}
