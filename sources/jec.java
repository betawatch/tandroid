// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jec extends jic {
    static {
        jic.h(new jec());
    }

    public static kic i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, hd6 hd6Var, View.OnClickListener onClickListener2) {
        kic M = kic.M(jec.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = hd6Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        int i;
        ImageView imageView;
        kec kecVar = (kec) view;
        CharSequence charSequence = kicVar.m;
        boolean z2 = kicVar.f;
        View.OnClickListener onClickListener = kicVar.E;
        Object obj = kicVar.H;
        hd6 hd6Var = obj != null ? (hd6) obj : null;
        boolean z3 = kicVar.u;
        View.OnClickListener onClickListener2 = kicVar.F;
        ImageView imageView2 = kecVar.n;
        TextView textView = kecVar.d;
        hec hecVar = kecVar.c;
        iec iecVar = kecVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : bn.cloneSpans(charSequence));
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
                th6 th6Var2 = new th6(iecVar, th6Var.a, th6Var.d, null);
                th6 th6Var3 = th6VarArr[i3];
                th6Var2.f = th6Var3.f;
                th6Var2.h = th6Var3.h;
                th6Var2.n = th6Var3.n;
                if (!th6Var3.n || hp2.h(gyb.u0(gyb.A6, kecVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, th6VarArr[i3].h);
                    imageView = imageView2;
                    th6Var2.a(gyb.p1(Math.min(1.0f, 0.07f / max), -1), gyb.p1(Math.min(1.0f, 0.115f / max), -1));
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
        if (!kecVar.h || z2) {
            i = 0;
            hecVar.setVisibility(z2 ? 0 : 8);
            iecVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            hecVar.setVisibility(0);
            iecVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = hecVar.animate().alpha(0.0f).withEndAction(new wrb(kecVar, (byte) 21));
            TimeInterpolator timeInterpolator = f73.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            iecVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        kecVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        kecVar.setClipChildren(z2);
        hecVar.setText(spannableStringBuilder);
        iecVar.setText(spannableStringBuilder);
        iecVar.setTextIsSelectable((z5 || !(th6VarArr == null || th6VarArr.length == 0)) ? i : 1);
        iecVar.setOnLinkPressListener(hd6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        kecVar.b = z;
        kecVar.setWillNotDraw(!z);
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        return TextUtils.equals(kicVar.m, kicVar2.m) && kicVar.f == kicVar2.f;
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new kec(context, cybVar);
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.d == kicVar2.d;
    }

    @Override // jic
    public final boolean f() {
        return false;
    }
}
