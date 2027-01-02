// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c13 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new c13());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        gse gseVar = (gse) view;
        gseVar.c(zefVar.m, zefVar.o, !zefVar.j);
        coa coaVar = gseVar.a;
        if (zefVar.m instanceof SpannableStringBuilder) {
            coaVar.setTextSize(1, 13.0f);
            coaVar.setTranslationY(pm.M(2.0f));
            coaVar.setTypeface(pm.r1("fonts/rmono.ttf"));
        }
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        gse gseVar = new gse(aveVar, context, true);
        fwe.h(eve.X5, aveVar, gseVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        fwe.x(gseVar, mutate, eve.F6, aveVar, PorterDuff.Mode.MULTIPLY);
        gseVar.setImage(mutate);
        gseVar.setImageClickListener(new mc1(this, context, gseVar));
        return gseVar;
    }
}
