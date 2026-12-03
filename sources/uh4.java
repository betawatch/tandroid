// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uh4 extends fj5 {
    public final /* synthetic */ gi4 E;
    public final TextView r;
    public final th4 s;
    public int w;
    public final sl x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uh4(gi4 gi4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        rtb rtbVar;
        this.E = gi4Var;
        int i = wtb.L6;
        rtbVar = ((e) gi4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        uub.X(textView, wtb.z6, gi4Var.getResourceProvider());
        textView.setText(of6.M0(gi4Var.getUserConfig().p() ? 2131750572 : 2131750571, null));
        textView.setGravity(5);
        int i2 = (of6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, sye.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        th4 th4Var = new th4(this, getContext());
        this.s = th4Var;
        this.x = new sl(th4Var, 320L, j63.h, 0);
        th4Var.setTextSize(ol.M(10.0f));
        th4Var.setTypeface(ol.o());
        th4Var.setGravity(5);
        th4Var.setPadding(ol.M(4.66f), 0, ol.M(4.66f), 0);
        int i3 = of6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(th4Var, sye.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        gi4 gi4Var = this.E;
        String M0 = of6.M0(gi4Var.getUserConfig().p() ? 2131750572 : 2131750571, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = wtb.r8;
            i2 = gi4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        th4 th4Var = this.s;
        if (!z2) {
            th4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).start();
            th4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(j63Var).start();
        }
    }

    public final void e(CharSequence charSequence, boolean z) {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z2 = false;
        if (charSequence.length() > 12) {
            charSequence = charSequence.subSequence(0, 12);
        }
        th4 th4Var = this.s;
        CharSequence m = sx3.m(charSequence, th4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !of6.a0) {
            z2 = true;
        }
        th4Var.c(m, z2, true);
    }
}
