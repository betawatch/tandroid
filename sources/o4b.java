// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class o4b extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new o4b());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        p4b p4bVar = (p4b) view;
        ImageView imageView = p4bVar.b;
        vn vnVar = p4bVar.a;
        int i = p4bVar.c;
        int i2 = cecVar.d;
        boolean z2 = i == i2;
        p4bVar.c = i2;
        vnVar.c(cecVar.m, z2, true);
        wtb.u0(cecVar.r ? wtb.o6 : wtb.G6);
        uub.U(vnVar, cecVar.r ? wtb.o6 : wtb.G6, null);
        uub.s(imageView, cecVar.r ? wtb.o6 : wtb.G6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(cecVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(k63.h);
        } else {
            imageView.setRotation(cecVar.f ? 0.0f : 180.0f);
        }
        p4bVar.d = z;
        p4bVar.setWillNotDraw(!z);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new p4b(context);
    }
}
