// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pk9 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new pk9());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        qk9 qk9Var = (qk9) view;
        rpc rpcVar = (rpc) d3fVar.H;
        int i = d3fVar.A;
        String str = (String) d3fVar.m;
        boolean z2 = d3fVar.e;
        qk9Var.getClass();
        ShapeDrawable I = aje.I(nm.M(20.0f), rpcVar.center_color | (-16777216));
        CharSequence charSequence = rpcVar.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = nm.y1(charSequence, str, qk9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new a3f(nm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        qk9Var.k(charSequence, 0, I);
        qk9Var.setChecked(z2);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        qk9 qk9Var = new qk9(0, wieVar, context, false, false);
        qk9Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        qk9Var.c(aje.y8, aje.z8);
        qk9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        qk9Var.c.setTranslationX(nm.M(2.0f));
        qk9Var.a(2);
        qk9Var.setBackground(null);
        return qk9Var;
    }
}
