// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f7b extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new f7b());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        g7b g7bVar = (g7b) view;
        ImageView imageView = g7bVar.b;
        io ioVar = g7bVar.a;
        int i = g7bVar.c;
        int i2 = sgcVar.d;
        boolean z2 = i == i2;
        g7bVar.c = i2;
        ioVar.c(sgcVar.m, z2, true);
        nwb.v0(sgcVar.r ? nwb.o6 : nwb.G6);
        lxb.U(ioVar, sgcVar.r ? nwb.o6 : nwb.G6, null);
        lxb.s(imageView, sgcVar.r ? nwb.o6 : nwb.G6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(sgcVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(t63.h);
        } else {
            imageView.setRotation(sgcVar.f ? 0.0f : 180.0f);
        }
        g7bVar.d = z;
        g7bVar.setWillNotDraw(!z);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new g7b(context);
    }
}
