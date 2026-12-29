// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t8b extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new t8b());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        u8b u8bVar = (u8b) view;
        ImageView imageView = u8bVar.b;
        vo voVar = u8bVar.a;
        int i = u8bVar.c;
        int i2 = v6fVar.d;
        boolean z2 = i == i2;
        u8bVar.c = i2;
        voVar.c(v6fVar.m, z2, true);
        yle.t0(v6fVar.r ? yle.i6 : yle.A6);
        ane.U(voVar, v6fVar.r ? yle.i6 : yle.A6, null);
        ane.s(imageView, v6fVar.r ? yle.i6 : yle.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(v6fVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(i63.h);
        } else {
            imageView.setRotation(v6fVar.f ? 0.0f : 180.0f);
        }
        u8bVar.d = z;
        u8bVar.setWillNotDraw(!z);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new u8b(context);
    }
}
