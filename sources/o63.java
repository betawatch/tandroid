// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o63 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new o63());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ind indVar = (ind) view;
        indVar.c(zaeVar.m, zaeVar.o, !zaeVar.j);
        y7b y7bVar = indVar.a;
        if (zaeVar.m instanceof SpannableStringBuilder) {
            y7bVar.setTextSize(1, 13.0f);
            y7bVar.setTranslationY(an.M(2.0f));
            y7bVar.setTypeface(an.r1("fonts/rmono.ttf"));
        }
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        ind indVar = new ind(bqdVar, context, true);
        hrd.h(fqd.X5, bqdVar, indVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        hrd.x(indVar, mutate, fqd.F6, bqdVar, PorterDuff.Mode.MULTIPLY);
        indVar.setImage(mutate);
        indVar.setImageClickListener(new oe1(this, context, indVar));
        return indVar;
    }
}
