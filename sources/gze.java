// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gze extends c3f {
    static {
        c3f.h(new gze());
    }

    public static d3f i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, jd6 jd6Var, View.OnClickListener onClickListener2) {
        d3f M = d3f.M(gze.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = jd6Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        int i;
        ImageView imageView;
        hze hzeVar = (hze) view;
        CharSequence charSequence = d3fVar.m;
        boolean z2 = d3fVar.f;
        View.OnClickListener onClickListener = d3fVar.E;
        Object obj = d3fVar.H;
        jd6 jd6Var = obj != null ? (jd6) obj : null;
        boolean z3 = d3fVar.u;
        View.OnClickListener onClickListener2 = d3fVar.F;
        ImageView imageView2 = hzeVar.n;
        TextView textView = hzeVar.d;
        eze ezeVar = hzeVar.c;
        fze fzeVar = hzeVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : nn.cloneSpans(charSequence));
        int i2 = 0;
        th6[] th6VarArr = (th6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), th6.class);
        if (th6VarArr != null) {
            while (i2 < th6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(th6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(th6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(th6VarArr[i2]);
                int i3 = i2;
                th6 th6Var = th6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                th6 th6Var2 = new th6(fzeVar, th6Var.a, th6Var.d, null);
                th6 th6Var3 = th6VarArr[i3];
                th6Var2.f = th6Var3.f;
                th6Var2.h = th6Var3.h;
                th6Var2.n = th6Var3.n;
                if (!th6Var3.n || ro2.h(aje.u0(aje.A6, hzeVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, th6VarArr[i3].h);
                    imageView = imageView2;
                    th6Var2.a(aje.q1(Math.min(1.0f, 0.07f / max), -1), aje.q1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(th6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!hzeVar.h || z2) {
            i = 0;
            ezeVar.setVisibility(z2 ? 0 : 8);
            fzeVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            ezeVar.setVisibility(0);
            fzeVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = ezeVar.animate().alpha(0.0f).withEndAction(new dwe(hzeVar, (byte) 3));
            TimeInterpolator timeInterpolator = h63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            fzeVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        hzeVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        hzeVar.setClipChildren(z2);
        ezeVar.setText(spannableStringBuilder);
        fzeVar.setText(spannableStringBuilder);
        fzeVar.setTextIsSelectable((z5 || !(th6VarArr == null || th6VarArr.length == 0)) ? i : 1);
        fzeVar.setOnLinkPressListener(jd6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        hzeVar.b = z;
        hzeVar.setWillNotDraw(!z);
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return TextUtils.equals(d3fVar.m, d3fVar2.m) && d3fVar.f == d3fVar2.f;
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new hze(context, wieVar);
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.d == d3fVar2.d;
    }

    @Override // c3f
    public final boolean f() {
        return false;
    }
}
