// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ngb extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ngb());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ogb ogbVar = (ogb) view;
        ImageView imageView = ogbVar.b;
        ko koVar = ogbVar.a;
        int i = ogbVar.c;
        int i2 = zqcVar.d;
        boolean z2 = i == i2;
        ogbVar.c = i2;
        koVar.c(zqcVar.m, z2, true);
        j6c.t0(zqcVar.r ? j6c.i6 : j6c.A6);
        m7c.U(koVar, zqcVar.r ? j6c.i6 : j6c.A6, null);
        m7c.s(imageView, zqcVar.r ? j6c.i6 : j6c.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(zqcVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(i83.h);
        } else {
            imageView.setRotation(zqcVar.f ? 0.0f : 180.0f);
        }
        ogbVar.d = z;
        ogbVar.setWillNotDraw(!z);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ogb(context);
    }
}
