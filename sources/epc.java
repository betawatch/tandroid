// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class epc extends gtc {
    static {
        gtc.h(new epc());
    }

    public static htc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, uj6 uj6Var, View.OnClickListener onClickListener2) {
        htc M = htc.M(epc.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = uj6Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        int i;
        ImageView imageView;
        fpc fpcVar = (fpc) view;
        CharSequence charSequence = htcVar.m;
        boolean z2 = htcVar.f;
        View.OnClickListener onClickListener = htcVar.E;
        Object obj = htcVar.H;
        uj6 uj6Var = obj != null ? (uj6) obj : null;
        boolean z3 = htcVar.u;
        View.OnClickListener onClickListener2 = htcVar.F;
        ImageView imageView2 = fpcVar.n;
        TextView textView = fpcVar.d;
        cpc cpcVar = fpcVar.c;
        dpc dpcVar = fpcVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : co.cloneSpans(charSequence));
        int i2 = 0;
        go6[] go6VarArr = (go6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), go6.class);
        if (go6VarArr != null) {
            while (i2 < go6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(go6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(go6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(go6VarArr[i2]);
                int i3 = i2;
                go6 go6Var = go6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                go6 go6Var2 = new go6(dpcVar, go6Var.a, go6Var.d, null);
                go6 go6Var3 = go6VarArr[i3];
                go6Var2.f = go6Var3.f;
                go6Var2.h = go6Var3.h;
                go6Var2.n = go6Var3.n;
                if (!go6Var3.n || or2.h(l8c.u0(l8c.A6, fpcVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, go6VarArr[i3].h);
                    imageView = imageView2;
                    go6Var2.a(l8c.q1(Math.min(1.0f, 0.07f / max), -1), l8c.q1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(go6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!fpcVar.h || z2) {
            i = 0;
            cpcVar.setVisibility(z2 ? 0 : 8);
            dpcVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            cpcVar.setVisibility(0);
            dpcVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = cpcVar.animate().alpha(0.0f).withEndAction(new bpc(fpcVar, (byte) 0));
            TimeInterpolator timeInterpolator = m93.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            dpcVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        fpcVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        fpcVar.setClipChildren(z2);
        cpcVar.setText(spannableStringBuilder);
        dpcVar.setText(spannableStringBuilder);
        dpcVar.setTextIsSelectable((z5 || !(go6VarArr == null || go6VarArr.length == 0)) ? i : 1);
        dpcVar.setOnLinkPressListener(uj6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        fpcVar.b = z;
        fpcVar.setWillNotDraw(!z);
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return TextUtils.equals(htcVar.m, htcVar2.m) && htcVar.f == htcVar2.f;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new fpc(context, h8cVar);
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d;
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}
