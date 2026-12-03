// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u33 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new u33());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        zqb zqbVar = (zqb) view;
        zqbVar.c(becVar.m, becVar.o, !becVar.j);
        kva kvaVar = zqbVar.a;
        if (becVar.m instanceof SpannableStringBuilder) {
            kvaVar.setTextSize(1, 13.0f);
            kvaVar.setTranslationY(ol.M(2.0f));
            kvaVar.setTypeface(ol.o1("fonts/rmono.ttf"));
        }
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        zqb zqbVar = new zqb(rtbVar, context, true);
        uub.h(wtb.d6, rtbVar, zqbVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        uub.x(zqbVar, mutate, wtb.L6, rtbVar, PorterDuff.Mode.MULTIPLY);
        zqbVar.setImage(mutate);
        zqbVar.setImageClickListener(new rc1(this, context, zqbVar));
        return zqbVar;
    }
}
