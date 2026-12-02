// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class u33 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new u33());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        arb arbVar = (arb) view;
        arbVar.c(cecVar.m, cecVar.o, !cecVar.j);
        lva lvaVar = arbVar.a;
        if (cecVar.m instanceof SpannableStringBuilder) {
            lvaVar.setTextSize(1, 13.0f);
            lvaVar.setTranslationY(ol.M(2.0f));
            lvaVar.setTypeface(ol.o1("fonts/rmono.ttf"));
        }
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        arb arbVar = new arb(stbVar, context, true);
        vub.h(xtb.d6, stbVar, arbVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        vub.x(arbVar, mutate, xtb.L6, stbVar, PorterDuff.Mode.MULTIPLY);
        arbVar.setImage(mutate);
        arbVar.setImageClickListener(new rc1(this, context, arbVar));
        return arbVar;
    }
}
