// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p2f extends u6f {
    static {
        u6f.h(new p2f());
    }

    public static v6f i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, nd6 nd6Var, View.OnClickListener onClickListener2) {
        v6f M = v6f.M(p2f.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = nd6Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        int i;
        ImageView imageView;
        q2f q2fVar = (q2f) view;
        CharSequence charSequence = v6fVar.m;
        boolean z2 = v6fVar.f;
        View.OnClickListener onClickListener = v6fVar.E;
        Object obj = v6fVar.H;
        nd6 nd6Var = obj != null ? (nd6) obj : null;
        boolean z3 = v6fVar.u;
        View.OnClickListener onClickListener2 = v6fVar.F;
        ImageView imageView2 = q2fVar.n;
        TextView textView = q2fVar.d;
        n2f n2fVar = q2fVar.c;
        o2f o2fVar = q2fVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : nn.cloneSpans(charSequence));
        int i2 = 0;
        xh6[] xh6VarArr = (xh6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xh6.class);
        if (xh6VarArr != null) {
            while (i2 < xh6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(xh6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(xh6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(xh6VarArr[i2]);
                int i3 = i2;
                xh6 xh6Var = xh6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                xh6 xh6Var2 = new xh6(o2fVar, xh6Var.a, xh6Var.d, null);
                xh6 xh6Var3 = xh6VarArr[i3];
                xh6Var2.f = xh6Var3.f;
                xh6Var2.h = xh6Var3.h;
                xh6Var2.n = xh6Var3.n;
                if (!xh6Var3.n || so2.h(yle.u0(yle.A6, q2fVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, xh6VarArr[i3].h);
                    imageView = imageView2;
                    xh6Var2.a(yle.q1(Math.min(1.0f, 0.07f / max), -1), yle.q1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(xh6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!q2fVar.h || z2) {
            i = 0;
            n2fVar.setVisibility(z2 ? 0 : 8);
            o2fVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            n2fVar.setVisibility(0);
            o2fVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = n2fVar.animate().alpha(0.0f).withEndAction(new axe(q2fVar, (byte) 7));
            TimeInterpolator timeInterpolator = i63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            o2fVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        q2fVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        q2fVar.setClipChildren(z2);
        n2fVar.setText(spannableStringBuilder);
        o2fVar.setText(spannableStringBuilder);
        o2fVar.setTextIsSelectable((z5 || !(xh6VarArr == null || xh6VarArr.length == 0)) ? i : 1);
        o2fVar.setOnLinkPressListener(nd6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        q2fVar.b = z;
        q2fVar.setWillNotDraw(!z);
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return TextUtils.equals(v6fVar.m, v6fVar2.m) && v6fVar.f == v6fVar2.f;
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new q2f(context, uleVar);
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d;
    }

    @Override // u6f
    public final boolean f() {
        return false;
    }
}
