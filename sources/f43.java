// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f43 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new f43());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        qtb qtbVar = (qtb) view;
        qtbVar.c(sgcVar.m, sgcVar.o, !sgcVar.j);
        dya dyaVar = qtbVar.a;
        if (sgcVar.m instanceof SpannableStringBuilder) {
            dyaVar.setTextSize(1, 13.0f);
            dyaVar.setTranslationY(bm.M(2.0f));
            dyaVar.setTypeface(bm.q1("fonts/rmono.ttf"));
        }
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        qtb qtbVar = new qtb(iwbVar, context, true);
        lxb.h(nwb.d6, iwbVar, qtbVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        lxb.x(qtbVar, mutate, nwb.L6, iwbVar, PorterDuff.Mode.MULTIPLY);
        qtbVar.setImage(mutate);
        qtbVar.setImageClickListener(new cd1(this, context, qtbVar));
        return qtbVar;
    }
}
