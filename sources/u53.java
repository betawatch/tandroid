// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u53 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new u53());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        l3c l3cVar = (l3c) view;
        l3cVar.c(zqcVar.m, zqcVar.o, !zqcVar.j);
        h7b h7bVar = l3cVar.a;
        if (zqcVar.m instanceof SpannableStringBuilder) {
            h7bVar.setTextSize(1, 13.0f);
            h7bVar.setTranslationY(cm.M(2.0f));
            h7bVar.setTypeface(cm.q1("fonts/rmono.ttf"));
        }
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        l3c l3cVar = new l3c(f6cVar, context, true);
        m7c.h(j6c.X5, f6cVar, l3cVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        m7c.x(l3cVar, mutate, j6c.F6, f6cVar, PorterDuff.Mode.MULTIPLY);
        l3cVar.setImage(mutate);
        l3cVar.setImageClickListener(new wd1(this, context, l3cVar));
        return l3cVar;
    }
}
