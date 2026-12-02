// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lz8 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new lz8());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        na6 na6Var = (na6) view;
        na6Var.setGravity(cecVar.A);
        Object obj = cecVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = cecVar.H;
            vub.X(na6Var, intValue, obj2 instanceof stb ? (stb) obj2 : null);
        } else {
            uub uubVar = vub.a;
            na6Var.setTag(R.id.theme_bind, null);
            na6Var.setTextColor((int) cecVar.C);
        }
        na6Var.setTextSize(1, cecVar.B);
        na6Var.setTypeface(cecVar.r ? ol.o() : null);
        int i = cecVar.i;
        na6Var.setPadding(i, 0, i, cecVar.k);
        na6Var.setText(cecVar.m);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new z21(context, null, (byte) 7);
    }
}
