// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n8b extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new n8b());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        o8b o8bVar = (o8b) view;
        ImageView imageView = o8bVar.b;
        jo joVar = o8bVar.a;
        int i = o8bVar.c;
        int i2 = zhcVar.d;
        boolean z2 = i == i2;
        o8bVar.c = i2;
        joVar.c(zhcVar.m, z2, true);
        vxb.t0(zhcVar.r ? vxb.i6 : vxb.A6);
        xyb.U(joVar, zhcVar.r ? vxb.i6 : vxb.A6, null);
        xyb.s(imageView, zhcVar.r ? vxb.i6 : vxb.A6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(zhcVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(f73.h);
        } else {
            imageView.setRotation(zhcVar.f ? 0.0f : 180.0f);
        }
        o8bVar.d = z;
        o8bVar.setWillNotDraw(!z);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new o8b(context);
    }
}
