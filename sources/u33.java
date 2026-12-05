// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u33 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new u33());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        nsb nsbVar = (nsb) view;
        nsbVar.c(rfcVar.m, rfcVar.o, !rfcVar.j);
        ywa ywaVar = nsbVar.a;
        if (rfcVar.m instanceof SpannableStringBuilder) {
            ywaVar.setTextSize(1, 13.0f);
            ywaVar.setTranslationY(pl.M(2.0f));
            ywaVar.setTypeface(pl.p1("fonts/rmono.ttf"));
        }
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        nsb nsbVar = new nsb(hvbVar, context, true);
        jwb.h(lvb.d6, hvbVar, nsbVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        jwb.x(nsbVar, mutate, lvb.L6, hvbVar, PorterDuff.Mode.MULTIPLY);
        nsbVar.setImage(mutate);
        nsbVar.setImageClickListener(new sc1(this, context, nsbVar));
        return nsbVar;
    }
}
