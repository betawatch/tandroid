// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lcc extends rgc {
    static {
        rgc.h(new lcc());
    }

    public static sgc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, hc6 hc6Var, View.OnClickListener onClickListener2) {
        sgc L = sgc.L(lcc.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = hc6Var;
        L.F = onClickListener2;
        return L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        int i;
        ImageView imageView;
        mcc mccVar = (mcc) view;
        CharSequence charSequence = sgcVar.m;
        boolean z2 = sgcVar.f;
        View.OnClickListener onClickListener = sgcVar.E;
        Object obj = sgcVar.H;
        hc6 hc6Var = obj != null ? (hc6) obj : null;
        boolean z3 = sgcVar.u;
        View.OnClickListener onClickListener2 = sgcVar.F;
        ImageView imageView2 = mccVar.n;
        TextView textView = mccVar.d;
        jcc jccVar = mccVar.c;
        kcc kccVar = mccVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : bn.cloneSpans(charSequence));
        int i2 = 0;
        tg6[] tg6VarArr = (tg6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), tg6.class);
        if (tg6VarArr != null) {
            while (i2 < tg6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(tg6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(tg6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(tg6VarArr[i2]);
                int i3 = i2;
                tg6 tg6Var = tg6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                tg6 tg6Var2 = new tg6(kccVar, tg6Var.a, tg6Var.d, null);
                tg6 tg6Var3 = tg6VarArr[i3];
                tg6Var2.f = tg6Var3.f;
                tg6Var2.h = tg6Var3.h;
                tg6Var2.n = tg6Var3.n;
                if (!tg6Var3.n || vo2.h(nwb.w0(nwb.G6, mccVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, tg6VarArr[i3].h);
                    imageView = imageView2;
                    tg6Var2.a(nwb.r1(Math.min(1.0f, 0.07f / max), -1), nwb.r1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(tg6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!mccVar.h || z2) {
            i = 0;
            jccVar.setVisibility(z2 ? 0 : 8);
            kccVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            jccVar.setVisibility(0);
            kccVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = jccVar.animate().alpha(0.0f).withEndAction(new psb(mccVar, (byte) 19));
            TimeInterpolator timeInterpolator = t63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            kccVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        mccVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        mccVar.setClipChildren(z2);
        jccVar.setText(spannableStringBuilder);
        kccVar.setText(spannableStringBuilder);
        kccVar.setTextIsSelectable((z5 || !(tg6VarArr == null || tg6VarArr.length == 0)) ? i : 1);
        kccVar.setOnLinkPressListener(hc6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        mccVar.b = z;
        mccVar.setWillNotDraw(!z);
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return TextUtils.equals(sgcVar.m, sgcVar2.m) && sgcVar.f == sgcVar2.f;
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new mcc(context, iwbVar);
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d;
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}
