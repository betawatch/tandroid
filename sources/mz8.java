// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mz8 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new mz8());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        oa6 oa6Var = (oa6) view;
        oa6Var.setGravity(cecVar.A);
        Object obj = cecVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = cecVar.H;
            uub.X(oa6Var, intValue, obj2 instanceof stb ? (stb) obj2 : null);
        } else {
            tub tubVar = uub.a;
            oa6Var.setTag(R.id.theme_bind, null);
            oa6Var.setTextColor((int) cecVar.C);
        }
        oa6Var.setTextSize(1, cecVar.B);
        oa6Var.setTypeface(cecVar.r ? pl.o() : null);
        int i = cecVar.i;
        oa6Var.setPadding(i, 0, i, cecVar.k);
        oa6Var.setText(cecVar.m);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new a31(context, null, (byte) 7);
    }
}
