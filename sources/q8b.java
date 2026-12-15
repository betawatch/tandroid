// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q8b extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new q8b());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        r8b r8bVar = (r8b) view;
        ImageView imageView = r8bVar.b;
        jo joVar = r8bVar.a;
        int i = r8bVar.c;
        int i2 = gicVar.d;
        boolean z2 = i == i2;
        r8bVar.c = i2;
        joVar.c(gicVar.m, z2, true);
        cyb.t0(gicVar.r ? cyb.i6 : cyb.A6);
        ezb.U(joVar, gicVar.r ? cyb.i6 : cyb.A6, null);
        ezb.s(imageView, gicVar.r ? cyb.i6 : cyb.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(gicVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(f73.h);
        } else {
            imageView.setRotation(gicVar.f ? 0.0f : 180.0f);
        }
        r8bVar.d = z;
        r8bVar.setWillNotDraw(!z);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new r8b(context);
    }
}
