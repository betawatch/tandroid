// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a6b extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new a6b());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        b6b b6bVar = (b6b) view;
        ImageView imageView = b6bVar.b;
        vn vnVar = b6bVar.a;
        int i = b6bVar.c;
        int i2 = rfcVar.d;
        boolean z2 = i == i2;
        b6bVar.c = i2;
        vnVar.c(rfcVar.m, z2, true);
        lvb.u0(rfcVar.r ? lvb.o6 : lvb.G6);
        jwb.U(vnVar, rfcVar.r ? lvb.o6 : lvb.G6, null);
        jwb.s(imageView, rfcVar.r ? lvb.o6 : lvb.G6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(rfcVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(j63.h);
        } else {
            imageView.setRotation(rfcVar.f ? 0.0f : 180.0f);
        }
        b6bVar.d = z;
        b6bVar.setWillNotDraw(!z);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new b6b(context);
    }
}
