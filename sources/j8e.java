// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j8e extends kce {
    static {
        kce.h(new j8e());
    }

    public static lce i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, oj6 oj6Var, View.OnClickListener onClickListener2) {
        lce M = lce.M(j8e.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = oj6Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        int i;
        ImageView imageView;
        k8e k8eVar = (k8e) view;
        CharSequence charSequence = lceVar.m;
        boolean z2 = lceVar.f;
        View.OnClickListener onClickListener = lceVar.E;
        Object obj = lceVar.H;
        oj6 oj6Var = obj != null ? (oj6) obj : null;
        boolean z3 = lceVar.u;
        View.OnClickListener onClickListener2 = lceVar.F;
        ImageView imageView2 = k8eVar.n;
        TextView textView = k8eVar.d;
        h8e h8eVar = k8eVar.c;
        i8e i8eVar = k8eVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : ao.cloneSpans(charSequence));
        int i2 = 0;
        zn6[] zn6VarArr = (zn6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zn6.class);
        if (zn6VarArr != null) {
            while (i2 < zn6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(zn6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(zn6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(zn6VarArr[i2]);
                int i3 = i2;
                zn6 zn6Var = zn6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                zn6 zn6Var2 = new zn6(i8eVar, zn6Var.a, zn6Var.d, null);
                zn6 zn6Var3 = zn6VarArr[i3];
                zn6Var2.f = zn6Var3.f;
                zn6Var2.h = zn6Var3.h;
                zn6Var2.n = zn6Var3.n;
                if (!zn6Var3.n || gr2.h(ord.u0(ord.A6, k8eVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, zn6VarArr[i3].h);
                    imageView = imageView2;
                    zn6Var2.a(ord.q1(Math.min(1.0f, 0.07f / max), -1), ord.q1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(zn6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!k8eVar.h || z2) {
            i = 0;
            h8eVar.setVisibility(z2 ? 0 : 8);
            i8eVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            h8eVar.setVisibility(0);
            i8eVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = h8eVar.animate().alpha(0.0f).withEndAction(new g8e(k8eVar, (byte) 0));
            TimeInterpolator timeInterpolator = d93.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            i8eVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        k8eVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        k8eVar.setClipChildren(z2);
        h8eVar.setText(spannableStringBuilder);
        i8eVar.setText(spannableStringBuilder);
        i8eVar.setTextIsSelectable((z5 || !(zn6VarArr == null || zn6VarArr.length == 0)) ? i : 1);
        i8eVar.setOnLinkPressListener(oj6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        k8eVar.b = z;
        k8eVar.setWillNotDraw(!z);
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return TextUtils.equals(lceVar.m, lceVar2.m) && lceVar.f == lceVar2.f;
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new k8e(context, krdVar);
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.d == lceVar2.d;
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
