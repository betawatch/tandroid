// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class e9c extends gdc {
    static {
        gdc.h(new e9c());
    }

    public static hdc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, s96 s96Var, View.OnClickListener onClickListener2) {
        hdc L = hdc.L(e9c.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = s96Var;
        L.F = onClickListener2;
        return L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        int i;
        ImageView imageView;
        f9c f9cVar = (f9c) view;
        CharSequence charSequence = hdcVar.m;
        boolean z2 = hdcVar.f;
        View.OnClickListener onClickListener = hdcVar.E;
        Object obj = hdcVar.H;
        s96 s96Var = obj != null ? (s96) obj : null;
        boolean z3 = hdcVar.u;
        View.OnClickListener onClickListener2 = hdcVar.F;
        ImageView imageView2 = f9cVar.n;
        TextView textView = f9cVar.d;
        c9c c9cVar = f9cVar.c;
        d9c d9cVar = f9cVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : gm.cloneSpans(charSequence));
        int i2 = 0;
        de6[] de6VarArr = (de6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), de6.class);
        if (de6VarArr != null) {
            while (i2 < de6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(de6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(de6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(de6VarArr[i2]);
                int i3 = i2;
                de6 de6Var = de6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                de6 de6Var2 = new de6(d9cVar, de6Var.a, de6Var.d, null);
                de6 de6Var3 = de6VarArr[i3];
                de6Var2.f = de6Var3.f;
                de6Var2.h = de6Var3.h;
                de6Var2.n = de6Var3.n;
                if (!de6Var3.n || yn2.h(etb.v0(etb.G6, f9cVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, de6VarArr[i3].h);
                    imageView = imageView2;
                    de6Var2.a(etb.p1(Math.min(1.0f, 0.07f / max), -1), etb.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(de6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!f9cVar.h || z2) {
            i = 0;
            c9cVar.setVisibility(z2 ? 0 : 8);
            d9cVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            c9cVar.setVisibility(0);
            d9cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = c9cVar.animate().alpha(0.0f).withEndAction(new hxb(f9cVar, (byte) 9));
            TimeInterpolator timeInterpolator = q53.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            d9cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        f9cVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        f9cVar.setClipChildren(z2);
        c9cVar.setText(spannableStringBuilder);
        d9cVar.setText(spannableStringBuilder);
        d9cVar.setTextIsSelectable((z5 || !(de6VarArr == null || de6VarArr.length == 0)) ? i : 1);
        d9cVar.setOnLinkPressListener(s96Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        f9cVar.b = z;
        f9cVar.setWillNotDraw(!z);
    }

    @Override // gdc
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        return TextUtils.equals(hdcVar.m, hdcVar2.m) && hdcVar.f == hdcVar2.f;
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new f9c(context, atbVar);
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.d == hdcVar2.d;
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
