// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fcc extends fgc {
    static {
        fgc.h(new fcc());
    }

    public static ggc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, gc6 gc6Var, View.OnClickListener onClickListener2) {
        ggc L = ggc.L(fcc.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = gc6Var;
        L.F = onClickListener2;
        return L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        int i;
        ImageView imageView;
        gcc gccVar = (gcc) view;
        CharSequence charSequence = ggcVar.m;
        boolean z2 = ggcVar.f;
        View.OnClickListener onClickListener = ggcVar.E;
        Object obj = ggcVar.H;
        gc6 gc6Var = obj != null ? (gc6) obj : null;
        boolean z3 = ggcVar.u;
        View.OnClickListener onClickListener2 = ggcVar.F;
        ImageView imageView2 = gccVar.n;
        TextView textView = gccVar.d;
        dcc dccVar = gccVar.c;
        ecc eccVar = gccVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : an.cloneSpans(charSequence));
        int i2 = 0;
        sg6[] sg6VarArr = (sg6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), sg6.class);
        if (sg6VarArr != null) {
            while (i2 < sg6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(sg6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(sg6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(sg6VarArr[i2]);
                int i3 = i2;
                sg6 sg6Var = sg6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                sg6 sg6Var2 = new sg6(eccVar, sg6Var.a, sg6Var.d, null);
                sg6 sg6Var3 = sg6VarArr[i3];
                sg6Var2.f = sg6Var3.f;
                sg6Var2.h = sg6Var3.h;
                sg6Var2.n = sg6Var3.n;
                if (!sg6Var3.n || vo2.h(jwb.w0(jwb.G6, gccVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, sg6VarArr[i3].h);
                    imageView = imageView2;
                    sg6Var2.a(jwb.r1(Math.min(1.0f, 0.07f / max), -1), jwb.r1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(sg6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!gccVar.h || z2) {
            i = 0;
            dccVar.setVisibility(z2 ? 0 : 8);
            eccVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            dccVar.setVisibility(0);
            eccVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = dccVar.animate().alpha(0.0f).withEndAction(new hub(gccVar, (byte) 17));
            TimeInterpolator timeInterpolator = r63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            eccVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        gccVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        gccVar.setClipChildren(z2);
        dccVar.setText(spannableStringBuilder);
        eccVar.setText(spannableStringBuilder);
        eccVar.setTextIsSelectable((z5 || !(sg6VarArr == null || sg6VarArr.length == 0)) ? i : 1);
        eccVar.setOnLinkPressListener(gc6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        gccVar.b = z;
        gccVar.setWillNotDraw(!z);
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return TextUtils.equals(ggcVar.m, ggcVar2.m) && ggcVar.f == ggcVar2.f;
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new gcc(context, ewbVar);
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d;
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
