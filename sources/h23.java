// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h23 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new h23());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        zob zobVar = (zob) view;
        zobVar.c(accVar.m, accVar.o, !accVar.j);
        nta ntaVar = zobVar.a;
        if (accVar.m instanceof SpannableStringBuilder) {
            ntaVar.setTextSize(1, 13.0f);
            ntaVar.setTranslationY(hl.M(2.0f));
            ntaVar.setTypeface(hl.o1("fonts/rmono.ttf"));
        }
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        zob zobVar = new zob(trbVar, context, true);
        vsb.h(xrb.d6, trbVar, zobVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        vsb.x(zobVar, mutate, xrb.L6, trbVar, PorterDuff.Mode.MULTIPLY);
        zobVar.setImage(mutate);
        zobVar.setImageClickListener(new ub1(this, context, zobVar));
        return zobVar;
    }
}
