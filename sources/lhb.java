// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lhb extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new lhb());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        mhb mhbVar = (mhb) view;
        ImageView imageView = mhbVar.b;
        kp kpVar = mhbVar.a;
        int i = mhbVar.c;
        int i2 = yrcVar.d;
        boolean z2 = i == i2;
        mhbVar.c = i2;
        kpVar.c(yrcVar.m, z2, true);
        d7c.t0(yrcVar.r ? d7c.i6 : d7c.A6);
        f8c.U(kpVar, yrcVar.r ? d7c.i6 : d7c.A6, null);
        f8c.s(imageView, yrcVar.r ? d7c.i6 : d7c.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(yrcVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(k93.h);
        } else {
            imageView.setRotation(yrcVar.f ? 0.0f : 180.0f);
        }
        mhbVar.d = z;
        mhbVar.setWillNotDraw(!z);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new mhb(context);
    }
}
