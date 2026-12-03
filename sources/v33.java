// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class v33 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new v33());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        arb arbVar = (arb) view;
        arbVar.c(cecVar.m, cecVar.o, !cecVar.j);
        lva lvaVar = arbVar.a;
        if (cecVar.m instanceof SpannableStringBuilder) {
            lvaVar.setTextSize(1, 13.0f);
            lvaVar.setTranslationY(pl.M(2.0f));
            lvaVar.setTypeface(pl.p1("fonts/rmono.ttf"));
        }
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        arb arbVar = new arb(stbVar, context, true);
        uub.h(wtb.d6, stbVar, arbVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        uub.x(arbVar, mutate, wtb.L6, stbVar, PorterDuff.Mode.MULTIPLY);
        arbVar.setImage(mutate);
        arbVar.setImageClickListener(new sc1(this, context, arbVar));
        return arbVar;
    }
}
