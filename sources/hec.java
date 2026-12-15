// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hec extends hic {
    static {
        hic.h(new hec());
    }

    public static iic i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, fd6 fd6Var, View.OnClickListener onClickListener2) {
        iic M = iic.M(hec.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = fd6Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        int i;
        ImageView imageView;
        iec iecVar = (iec) view;
        CharSequence charSequence = iicVar.m;
        boolean z2 = iicVar.f;
        View.OnClickListener onClickListener = iicVar.E;
        Object obj = iicVar.H;
        fd6 fd6Var = obj != null ? (fd6) obj : null;
        boolean z3 = iicVar.u;
        View.OnClickListener onClickListener2 = iicVar.F;
        ImageView imageView2 = iecVar.n;
        TextView textView = iecVar.d;
        fec fecVar = iecVar.c;
        gec gecVar = iecVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : bn.cloneSpans(charSequence));
        int i2 = 0;
        rh6[] rh6VarArr = (rh6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), rh6.class);
        if (rh6VarArr != null) {
            while (i2 < rh6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(rh6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(rh6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(rh6VarArr[i2]);
                int i3 = i2;
                rh6 rh6Var = rh6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                rh6 rh6Var2 = new rh6(gecVar, rh6Var.a, rh6Var.d, null);
                rh6 rh6Var3 = rh6VarArr[i3];
                rh6Var2.f = rh6Var3.f;
                rh6Var2.h = rh6Var3.h;
                rh6Var2.n = rh6Var3.n;
                if (!rh6Var3.n || hp2.h(eyb.u0(eyb.A6, iecVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, rh6VarArr[i3].h);
                    imageView = imageView2;
                    rh6Var2.a(eyb.p1(Math.min(1.0f, 0.07f / max), -1), eyb.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(rh6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!iecVar.h || z2) {
            i = 0;
            fecVar.setVisibility(z2 ? 0 : 8);
            gecVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            fecVar.setVisibility(0);
            gecVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = fecVar.animate().alpha(0.0f).withEndAction(new fub(iecVar, (byte) 20));
            TimeInterpolator timeInterpolator = f73.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            gecVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        iecVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        iecVar.setClipChildren(z2);
        fecVar.setText(spannableStringBuilder);
        gecVar.setText(spannableStringBuilder);
        gecVar.setTextIsSelectable((z5 || !(rh6VarArr == null || rh6VarArr.length == 0)) ? i : 1);
        gecVar.setOnLinkPressListener(fd6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        iecVar.b = z;
        iecVar.setWillNotDraw(!z);
    }

    @Override // hic
    public final boolean c(iic iicVar, iic iicVar2) {
        return TextUtils.equals(iicVar.m, iicVar2.m) && iicVar.f == iicVar2.f;
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new iec(context, aybVar);
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        return iicVar.d == iicVar2.d;
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
