// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j6b extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new j6b());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        k6b k6bVar = (k6b) view;
        ImageView imageView = k6bVar.b;
        ao aoVar = k6bVar.a;
        int i = k6bVar.c;
        int i2 = yfcVar.d;
        boolean z2 = i == i2;
        k6bVar.c = i2;
        aoVar.c(yfcVar.m, z2, true);
        svb.v0(yfcVar.r ? svb.o6 : svb.G6);
        qwb.U(aoVar, yfcVar.r ? svb.o6 : svb.G6, null);
        qwb.s(imageView, yfcVar.r ? svb.o6 : svb.G6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(yfcVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(n63.h);
        } else {
            imageView.setRotation(yfcVar.f ? 0.0f : 180.0f);
        }
        k6bVar.d = z;
        k6bVar.setWillNotDraw(!z);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new k6b(context);
    }
}
