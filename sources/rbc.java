// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rbc extends xfc {
    static {
        xfc.h(new rbc());
    }

    public static yfc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, cb6 cb6Var, View.OnClickListener onClickListener2) {
        yfc L = yfc.L(rbc.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = cb6Var;
        L.F = onClickListener2;
        return L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        int i;
        ImageView imageView;
        sbc sbcVar = (sbc) view;
        CharSequence charSequence = yfcVar.m;
        boolean z2 = yfcVar.f;
        View.OnClickListener onClickListener = yfcVar.E;
        Object obj = yfcVar.H;
        cb6 cb6Var = obj != null ? (cb6) obj : null;
        boolean z3 = yfcVar.u;
        View.OnClickListener onClickListener2 = yfcVar.F;
        ImageView imageView2 = sbcVar.n;
        TextView textView = sbcVar.d;
        pbc pbcVar = sbcVar.c;
        qbc qbcVar = sbcVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : um.cloneSpans(charSequence));
        int i2 = 0;
        of6[] of6VarArr = (of6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), of6.class);
        if (of6VarArr != null) {
            while (i2 < of6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(of6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(of6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(of6VarArr[i2]);
                int i3 = i2;
                of6 of6Var = of6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                of6 of6Var2 = new of6(qbcVar, of6Var.a, of6Var.d, null);
                of6 of6Var3 = of6VarArr[i3];
                of6Var2.f = of6Var3.f;
                of6Var2.h = of6Var3.h;
                of6Var2.n = of6Var3.n;
                if (!of6Var3.n || qo2.h(svb.w0(svb.G6, sbcVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, of6VarArr[i3].h);
                    imageView = imageView2;
                    of6Var2.a(svb.r1(Math.min(1.0f, 0.07f / max), -1), svb.r1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(of6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!sbcVar.h || z2) {
            i = 0;
            pbcVar.setVisibility(z2 ? 0 : 8);
            qbcVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            pbcVar.setVisibility(0);
            qbcVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = pbcVar.animate().alpha(0.0f).withEndAction(new wub(sbcVar, (byte) 13));
            TimeInterpolator timeInterpolator = n63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            qbcVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        sbcVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        sbcVar.setClipChildren(z2);
        pbcVar.setText(spannableStringBuilder);
        qbcVar.setText(spannableStringBuilder);
        qbcVar.setTextIsSelectable((z5 || !(of6VarArr == null || of6VarArr.length == 0)) ? i : 1);
        qbcVar.setOnLinkPressListener(cb6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        sbcVar.b = z;
        sbcVar.setWillNotDraw(!z);
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return TextUtils.equals(yfcVar.m, yfcVar2.m) && yfcVar.f == yfcVar2.f;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new sbc(context, nvbVar);
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d;
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
