// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d43 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new d43());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ltb ltbVar = (ltb) view;
        ltbVar.c(ggcVar.m, ggcVar.o, !ggcVar.j);
        xxa xxaVar = ltbVar.a;
        if (ggcVar.m instanceof SpannableStringBuilder) {
            xxaVar.setTextSize(1, 13.0f);
            xxaVar.setTranslationY(am.M(2.0f));
            xxaVar.setTypeface(am.q1("fonts/rmono.ttf"));
        }
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        ltb ltbVar = new ltb(ewbVar, context, true);
        hxb.h(jwb.d6, ewbVar, ltbVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        hxb.x(ltbVar, mutate, jwb.L6, ewbVar, PorterDuff.Mode.MULTIPLY);
        ltbVar.setImage(mutate);
        ltbVar.setImageClickListener(new cd1(this, context, ltbVar));
        return ltbVar;
    }
}
