// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q6c extends sac {
    static {
        sac.h(new q6c());
    }

    public static tac i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, r76 r76Var, View.OnClickListener onClickListener2) {
        tac K = tac.K(q6c.class);
        K.d = i;
        K.m = charSequence;
        K.f = z;
        K.u = false;
        K.E = onClickListener;
        K.H = r76Var;
        K.F = onClickListener2;
        return K;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        int i;
        ImageView imageView;
        r6c r6cVar = (r6c) view;
        CharSequence charSequence = tacVar.m;
        boolean z2 = tacVar.f;
        View.OnClickListener onClickListener = tacVar.E;
        Object obj = tacVar.H;
        r76 r76Var = obj != null ? (r76) obj : null;
        boolean z3 = tacVar.u;
        View.OnClickListener onClickListener2 = tacVar.F;
        ImageView imageView2 = r6cVar.n;
        TextView textView = r6cVar.d;
        o6c o6cVar = r6cVar.c;
        p6c p6cVar = r6cVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : gm.cloneSpans(charSequence));
        int i2 = 0;
        cc6[] cc6VarArr = (cc6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cc6.class);
        if (cc6VarArr != null) {
            while (i2 < cc6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(cc6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(cc6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(cc6VarArr[i2]);
                int i3 = i2;
                cc6 cc6Var = cc6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                cc6 cc6Var2 = new cc6(p6cVar, cc6Var.a, cc6Var.d, null);
                cc6 cc6Var3 = cc6VarArr[i3];
                cc6Var2.f = cc6Var3.f;
                cc6Var2.h = cc6Var3.h;
                cc6Var2.n = cc6Var3.n;
                if (!cc6Var3.n || en2.h(pqb.v0(pqb.G6, r6cVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, cc6VarArr[i3].h);
                    imageView = imageView2;
                    cc6Var2.a(pqb.p1(Math.min(1.0f, 0.07f / max), -1), pqb.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(cc6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!r6cVar.h || z2) {
            i = 0;
            o6cVar.setVisibility(z2 ? 0 : 8);
            p6cVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            o6cVar.setVisibility(0);
            p6cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = o6cVar.animate().alpha(0.0f).withEndAction(new l1c(r6cVar, (byte) 3));
            TimeInterpolator timeInterpolator = t43.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            p6cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        r6cVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        r6cVar.setClipChildren(z2);
        o6cVar.setText(spannableStringBuilder);
        p6cVar.setText(spannableStringBuilder);
        p6cVar.setTextIsSelectable((z5 || !(cc6VarArr == null || cc6VarArr.length == 0)) ? i : 1);
        p6cVar.setOnLinkPressListener(r76Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        r6cVar.b = z;
        r6cVar.setWillNotDraw(!z);
    }

    @Override // sac
    public final boolean c(tac tacVar, tac tacVar2) {
        return TextUtils.equals(tacVar.m, tacVar2.m) && tacVar.f == tacVar2.f;
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new r6c(context, kqbVar);
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d;
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
