// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class k1b extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new k1b());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        l1b l1bVar = (l1b) view;
        ImageView imageView = l1bVar.b;
        hn hnVar = l1bVar.a;
        int i = l1bVar.c;
        int i2 = tacVar.d;
        boolean z2 = i == i2;
        l1bVar.c = i2;
        hnVar.c(tacVar.m, z2, true);
        pqb.u0(tacVar.r ? pqb.o6 : pqb.G6);
        nrb.U(hnVar, tacVar.r ? pqb.o6 : pqb.G6, null);
        nrb.s(imageView, tacVar.r ? pqb.o6 : pqb.G6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(tacVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(t43.h);
        } else {
            imageView.setRotation(tacVar.f ? 0.0f : 180.0f);
        }
        l1bVar.d = z;
        l1bVar.setWillNotDraw(!z);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new l1b(context);
    }
}
