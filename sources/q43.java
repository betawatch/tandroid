// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q43 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new q43());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        gvb gvbVar = (gvb) view;
        gvbVar.c(gicVar.m, gicVar.o, !gicVar.j);
        kza kzaVar = gvbVar.a;
        if (gicVar.m instanceof SpannableStringBuilder) {
            kzaVar.setTextSize(1, 13.0f);
            kzaVar.setTranslationY(bm.M(2.0f));
            kzaVar.setTypeface(bm.q1("fonts/rmono.ttf"));
        }
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        gvb gvbVar = new gvb(yxbVar, context, true);
        ezb.h(cyb.X5, yxbVar, gvbVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        ezb.x(gvbVar, mutate, cyb.F6, yxbVar, PorterDuff.Mode.MULTIPLY);
        gvbVar.setImage(mutate);
        gvbVar.setImageClickListener(new fd1(this, context, gvbVar));
        return gvbVar;
    }
}
