// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n4b extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new n4b());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        o4b o4bVar = (o4b) view;
        ImageView imageView = o4bVar.b;
        un unVar = o4bVar.a;
        int i = o4bVar.c;
        int i2 = becVar.d;
        boolean z2 = i == i2;
        o4bVar.c = i2;
        unVar.c(becVar.m, z2, true);
        wtb.u0(becVar.r ? wtb.o6 : wtb.G6);
        uub.U(unVar, becVar.r ? wtb.o6 : wtb.G6, null);
        uub.s(imageView, becVar.r ? wtb.o6 : wtb.G6, null, PorterDuff.Mode.SRC_IN);
        if (z2) {
            imageView.animate().rotation(becVar.f ? 0.0f : 180.0f).setDuration(340L).setInterpolator(j63.h);
        } else {
            imageView.setRotation(becVar.f ? 0.0f : 180.0f);
        }
        o4bVar.d = z;
        o4bVar.setWillNotDraw(!z);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new o4b(context);
    }
}
