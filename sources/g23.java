// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g23 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new g23());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        rnb rnbVar = (rnb) view;
        rnbVar.c(tacVar.m, tacVar.o, !tacVar.j);
        fsa fsaVar = rnbVar.a;
        if (tacVar.m instanceof SpannableStringBuilder) {
            fsaVar.setTextSize(1, 13.0f);
            fsaVar.setTranslationY(gl.M(2.0f));
            fsaVar.setTypeface(gl.o1("fonts/rmono.ttf"));
        }
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        rnb rnbVar = new rnb(kqbVar, context, true);
        nrb.h(pqb.d6, kqbVar, rnbVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        nrb.x(rnbVar, mutate, pqb.L6, kqbVar, PorterDuff.Mode.MULTIPLY);
        rnbVar.setImage(mutate);
        rnbVar.setImageClickListener(new ub1(this, context, rnbVar));
        return rnbVar;
    }
}
