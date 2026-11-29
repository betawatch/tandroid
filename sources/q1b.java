// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q1b extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new q1b());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        r1b r1bVar = (r1b) view;
        ImageView imageView = r1bVar.b;
        jo joVar = r1bVar.a;
        int i = r1bVar.c;
        int i2 = ebcVar.d;
        boolean z2 = i == i2;
        r1bVar.c = i2;
        joVar.c(ebcVar.m, z2, true);
        brb.u0(ebcVar.r ? brb.o6 : brb.G6);
        asb.U(joVar, ebcVar.r ? brb.o6 : brb.G6, null);
        asb.s(imageView, ebcVar.r ? brb.o6 : brb.G6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(ebcVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(r53.h);
        } else {
            imageView.setRotation(ebcVar.f ? 0.0f : 180.0f);
        }
        r1bVar.d = z;
        r1bVar.setWillNotDraw(!z);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new r1b(context);
    }
}
