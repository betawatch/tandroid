// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a7c extends dbc {
    static {
        dbc.h(new a7c());
    }

    public static ebc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, m86 m86Var, View.OnClickListener onClickListener2) {
        ebc K = ebc.K(a7c.class);
        K.d = i;
        K.m = charSequence;
        K.f = z;
        K.u = false;
        K.E = onClickListener;
        K.H = m86Var;
        K.F = onClickListener2;
        return K;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        int i;
        ImageView imageView;
        b7c b7cVar = (b7c) view;
        CharSequence charSequence = ebcVar.m;
        boolean z2 = ebcVar.f;
        View.OnClickListener onClickListener = ebcVar.E;
        Object obj = ebcVar.H;
        m86 m86Var = obj != null ? (m86) obj : null;
        boolean z3 = ebcVar.u;
        View.OnClickListener onClickListener2 = ebcVar.F;
        ImageView imageView2 = b7cVar.n;
        TextView textView = b7cVar.d;
        y6c y6cVar = b7cVar.c;
        z6c z6cVar = b7cVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : hn.cloneSpans(charSequence));
        int i2 = 0;
        xc6[] xc6VarArr = (xc6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xc6.class);
        if (xc6VarArr != null) {
            while (i2 < xc6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(xc6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(xc6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(xc6VarArr[i2]);
                int i3 = i2;
                xc6 xc6Var = xc6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                xc6 xc6Var2 = new xc6(z6cVar, xc6Var.a, xc6Var.d, null);
                xc6 xc6Var3 = xc6VarArr[i3];
                xc6Var2.f = xc6Var3.f;
                xc6Var2.h = xc6Var3.h;
                xc6Var2.n = xc6Var3.n;
                if (!xc6Var3.n || co2.h(brb.v0(brb.G6, b7cVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, xc6VarArr[i3].h);
                    imageView = imageView2;
                    xc6Var2.a(brb.p1(Math.min(1.0f, 0.07f / max), -1), brb.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(xc6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!b7cVar.h || z2) {
            i = 0;
            y6cVar.setVisibility(z2 ? 0 : 8);
            z6cVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            y6cVar.setVisibility(0);
            z6cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = y6cVar.animate().alpha(0.0f).withEndAction(new l0c(b7cVar, (byte) 5));
            TimeInterpolator timeInterpolator = r53.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            z6cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        b7cVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        b7cVar.setClipChildren(z2);
        y6cVar.setText(spannableStringBuilder);
        z6cVar.setText(spannableStringBuilder);
        z6cVar.setTextIsSelectable((z5 || !(xc6VarArr == null || xc6VarArr.length == 0)) ? i : 1);
        z6cVar.setOnLinkPressListener(m86Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        b7cVar.b = z;
        b7cVar.setWillNotDraw(!z);
    }

    @Override // dbc
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        return TextUtils.equals(ebcVar.m, ebcVar2.m) && ebcVar.f == ebcVar2.f;
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new b7c(context, wqbVar);
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.d == ebcVar2.d;
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
