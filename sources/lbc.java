// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lbc extends qfc {
    static {
        qfc.h(new lbc());
    }

    public static rfc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, xa6 xa6Var, View.OnClickListener onClickListener2) {
        rfc L = rfc.L(lbc.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = xa6Var;
        L.F = onClickListener2;
        return L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        int i;
        ImageView imageView;
        mbc mbcVar = (mbc) view;
        CharSequence charSequence = rfcVar.m;
        boolean z2 = rfcVar.f;
        View.OnClickListener onClickListener = rfcVar.E;
        Object obj = rfcVar.H;
        xa6 xa6Var = obj != null ? (xa6) obj : null;
        boolean z3 = rfcVar.u;
        View.OnClickListener onClickListener2 = rfcVar.F;
        ImageView imageView2 = mbcVar.n;
        TextView textView = mbcVar.d;
        jbc jbcVar = mbcVar.c;
        kbc kbcVar = mbcVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : pm.cloneSpans(charSequence));
        int i2 = 0;
        jf6[] jf6VarArr = (jf6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), jf6.class);
        if (jf6VarArr != null) {
            while (i2 < jf6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(jf6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(jf6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(jf6VarArr[i2]);
                int i3 = i2;
                jf6 jf6Var = jf6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                jf6 jf6Var2 = new jf6(kbcVar, jf6Var.a, jf6Var.d, null);
                jf6 jf6Var3 = jf6VarArr[i3];
                jf6Var2.f = jf6Var3.f;
                jf6Var2.h = jf6Var3.h;
                jf6Var2.n = jf6Var3.n;
                if (!jf6Var3.n || mo2.h(lvb.v0(lvb.G6, mbcVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, jf6VarArr[i3].h);
                    imageView = imageView2;
                    jf6Var2.a(lvb.p1(Math.min(1.0f, 0.07f / max), -1), lvb.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(jf6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!mbcVar.h || z2) {
            i = 0;
            jbcVar.setVisibility(z2 ? 0 : 8);
            kbcVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            jbcVar.setVisibility(0);
            kbcVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = jbcVar.animate().alpha(0.0f).withEndAction(new pub(mbcVar, (byte) 13));
            TimeInterpolator timeInterpolator = j63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            kbcVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        mbcVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        mbcVar.setClipChildren(z2);
        jbcVar.setText(spannableStringBuilder);
        kbcVar.setText(spannableStringBuilder);
        kbcVar.setTextIsSelectable((z5 || !(jf6VarArr == null || jf6VarArr.length == 0)) ? i : 1);
        kbcVar.setOnLinkPressListener(xa6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        mbcVar.b = z;
        mbcVar.setWillNotDraw(!z);
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return TextUtils.equals(rfcVar.m, rfcVar2.m) && rfcVar.f == rfcVar2.f;
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new mbc(context, hvbVar);
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.d == rfcVar2.d;
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }
}
