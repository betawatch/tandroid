// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fec extends fic {
    static {
        fic.h(new fec());
    }

    public static gic i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, ed6 ed6Var, View.OnClickListener onClickListener2) {
        gic M = gic.M(fec.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = ed6Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        int i;
        ImageView imageView;
        gec gecVar = (gec) view;
        CharSequence charSequence = gicVar.m;
        boolean z2 = gicVar.f;
        View.OnClickListener onClickListener = gicVar.E;
        Object obj = gicVar.H;
        ed6 ed6Var = obj != null ? (ed6) obj : null;
        boolean z3 = gicVar.u;
        View.OnClickListener onClickListener2 = gicVar.F;
        ImageView imageView2 = gecVar.n;
        TextView textView = gecVar.d;
        dec decVar = gecVar.c;
        eec eecVar = gecVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : bn.cloneSpans(charSequence));
        int i2 = 0;
        qh6[] qh6VarArr = (qh6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qh6.class);
        if (qh6VarArr != null) {
            while (i2 < qh6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(qh6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(qh6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(qh6VarArr[i2]);
                int i3 = i2;
                qh6 qh6Var = qh6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                qh6 qh6Var2 = new qh6(eecVar, qh6Var.a, qh6Var.d, null);
                qh6 qh6Var3 = qh6VarArr[i3];
                qh6Var2.f = qh6Var3.f;
                qh6Var2.h = qh6Var3.h;
                qh6Var2.n = qh6Var3.n;
                if (!qh6Var3.n || hp2.h(cyb.u0(cyb.A6, gecVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, qh6VarArr[i3].h);
                    imageView = imageView2;
                    qh6Var2.a(cyb.p1(Math.min(1.0f, 0.07f / max), -1), cyb.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(qh6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!gecVar.h || z2) {
            i = 0;
            decVar.setVisibility(z2 ? 0 : 8);
            eecVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            decVar.setVisibility(0);
            eecVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = decVar.animate().alpha(0.0f).withEndAction(new cub(gecVar, (byte) 20));
            TimeInterpolator timeInterpolator = f73.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            eecVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        gecVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        gecVar.setClipChildren(z2);
        decVar.setText(spannableStringBuilder);
        eecVar.setText(spannableStringBuilder);
        eecVar.setTextIsSelectable((z5 || !(qh6VarArr == null || qh6VarArr.length == 0)) ? i : 1);
        eecVar.setOnLinkPressListener(ed6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        gecVar.b = z;
        gecVar.setWillNotDraw(!z);
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return TextUtils.equals(gicVar.m, gicVar2.m) && gicVar.f == gicVar2.f;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new gec(context, yxbVar);
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d;
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}
