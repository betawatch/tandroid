// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class m43 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new m43());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        qxb qxbVar = (qxb) view;
        qxbVar.c(ykcVar.m, ykcVar.o, !ykcVar.j);
        j1b j1bVar = qxbVar.a;
        if (ykcVar.m instanceof SpannableStringBuilder) {
            j1bVar.setTextSize(1, 13.0f);
            j1bVar.setTranslationY(bm.M(2.0f));
            j1bVar.setTypeface(bm.r1("fonts/rmono.ttf"));
        }
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        qxb qxbVar = new qxb(k0cVar, context, true);
        r1c.h(p0c.X5, k0cVar, qxbVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        r1c.x(qxbVar, mutate, p0c.F6, k0cVar, PorterDuff.Mode.MULTIPLY);
        qxbVar.setImage(mutate);
        qxbVar.setImageClickListener(new cd1(this, context, qxbVar));
        return qxbVar;
    }
}
