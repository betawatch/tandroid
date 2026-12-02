// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        un unVar = p4bVar.a;
        int i = p4bVar.c;
        int i2 = cecVar.d;
        boolean z2 = i == i2;
        p4bVar.c = i2;
        unVar.c(cecVar.m, z2, true);
        xtb.u0(cecVar.r ? xtb.o6 : xtb.G6);
        vub.U(unVar, cecVar.r ? xtb.o6 : xtb.G6, null);
        vub.s(imageView, cecVar.r ? xtb.o6 : xtb.G6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(cecVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(j63.h);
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
