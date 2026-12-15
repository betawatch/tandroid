// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class q43 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new q43());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        kvb kvbVar = (kvb) view;
        kvbVar.c(kicVar.m, kicVar.o, !kicVar.j);
        nza nzaVar = kvbVar.a;
        if (kicVar.m instanceof SpannableStringBuilder) {
            nzaVar.setTextSize(1, 13.0f);
            nzaVar.setTranslationY(bm.M(2.0f));
            nzaVar.setTypeface(bm.q1("fonts/rmono.ttf"));
        }
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        kvb kvbVar = new kvb(cybVar, context, true);
        izb.h(gyb.X5, cybVar, kvbVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        izb.x(kvbVar, mutate, gyb.F6, cybVar, PorterDuff.Mode.MULTIPLY);
        kvbVar.setImage(mutate);
        kvbVar.setImageClickListener(new fd1(this, context, kvbVar));
        return kvbVar;
    }
}
