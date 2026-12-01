// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b33 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new b33());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        fqb fqbVar = (fqb) view;
        fqbVar.c(fdcVar.m, fdcVar.o, !fdcVar.j);
        rua ruaVar = fqbVar.a;
        if (fdcVar.m instanceof SpannableStringBuilder) {
            ruaVar.setTextSize(1, 13.0f);
            ruaVar.setTranslationY(gl.M(2.0f));
            ruaVar.setTypeface(gl.o1("fonts/rmono.ttf"));
        }
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        fqb fqbVar = new fqb(ysbVar, context, true);
        aub.h(ctb.d6, ysbVar, fqbVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        aub.x(fqbVar, mutate, ctb.L6, ysbVar, PorterDuff.Mode.MULTIPLY);
        fqbVar.setImage(mutate);
        fqbVar.setImageClickListener(new fc1(this, context, fqbVar));
        return fqbVar;
    }
}
