// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s33 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new s33());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        dge dgeVar = (dge) view;
        dgeVar.c(d3fVar.m, d3fVar.o, !d3fVar.j);
        vxa vxaVar = dgeVar.a;
        if (d3fVar.m instanceof SpannableStringBuilder) {
            vxaVar.setTextSize(1, 13.0f);
            vxaVar.setTranslationY(nm.M(2.0f));
            vxaVar.setTypeface(nm.r1("fonts/rmono.ttf"));
        }
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        dge dgeVar = new dge(wieVar, context, true);
        cke.h(aje.X5, wieVar, dgeVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        cke.x(dgeVar, mutate, aje.F6, wieVar, PorterDuff.Mode.MULTIPLY);
        dgeVar.setImage(mutate);
        dgeVar.setImageClickListener(new gd1(this, context, dgeVar));
        return dgeVar;
    }
}
