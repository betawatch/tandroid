// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c9c extends edc {
    static {
        edc.h(new c9c());
    }

    public static fdc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, s96 s96Var, View.OnClickListener onClickListener2) {
        fdc L = fdc.L(c9c.class);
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
    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        int i;
        ImageView imageView;
        d9c d9cVar = (d9c) view;
        CharSequence charSequence = fdcVar.m;
        boolean z2 = fdcVar.f;
        View.OnClickListener onClickListener = fdcVar.E;
        Object obj = fdcVar.H;
        s96 s96Var = obj != null ? (s96) obj : null;
        boolean z3 = fdcVar.u;
        View.OnClickListener onClickListener2 = fdcVar.F;
        ImageView imageView2 = d9cVar.n;
        TextView textView = d9cVar.d;
        a9c a9cVar = d9cVar.c;
        b9c b9cVar = d9cVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : gm.cloneSpans(charSequence));
        int i2 = 0;
        ee6[] ee6VarArr = (ee6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ee6.class);
        if (ee6VarArr != null) {
            while (i2 < ee6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(ee6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(ee6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(ee6VarArr[i2]);
                int i3 = i2;
                ee6 ee6Var = ee6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                ee6 ee6Var2 = new ee6(b9cVar, ee6Var.a, ee6Var.d, null);
                ee6 ee6Var3 = ee6VarArr[i3];
                ee6Var2.f = ee6Var3.f;
                ee6Var2.h = ee6Var3.h;
                ee6Var2.n = ee6Var3.n;
                if (!ee6Var3.n || yn2.h(ctb.v0(ctb.G6, d9cVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, ee6VarArr[i3].h);
                    imageView = imageView2;
                    ee6Var2.a(ctb.p1(Math.min(1.0f, 0.07f / max), -1), ctb.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(ee6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!d9cVar.h || z2) {
            i = 0;
            a9cVar.setVisibility(z2 ? 0 : 8);
            b9cVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            a9cVar.setVisibility(0);
            b9cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = a9cVar.animate().alpha(0.0f).withEndAction(new ixb(d9cVar, (byte) 7));
            TimeInterpolator timeInterpolator = q53.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            b9cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        d9cVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        d9cVar.setClipChildren(z2);
        a9cVar.setText(spannableStringBuilder);
        b9cVar.setText(spannableStringBuilder);
        b9cVar.setTextIsSelectable((z5 || !(ee6VarArr == null || ee6VarArr.length == 0)) ? i : 1);
        b9cVar.setOnLinkPressListener(s96Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        d9cVar.b = z;
        d9cVar.setWillNotDraw(!z);
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        return TextUtils.equals(fdcVar.m, fdcVar2.m) && fdcVar.f == fdcVar2.f;
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new d9c(context, ysbVar);
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d;
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
