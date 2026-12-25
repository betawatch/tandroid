// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class un4 extends tr5 {
    public final /* synthetic */ eo4 H;
    public final TextView r;
    public final tn4 s;
    public int w;
    public final gn x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public un4(eo4 eo4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        z6c z6cVar;
        this.H = eo4Var;
        int i = d7c.F6;
        z6cVar = ((e) eo4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        f8c.X(textView, d7c.t6, eo4Var.getResourceProvider());
        textView.setText(uo6.M0(eo4Var.getUserConfig().p() ? 2131750538 : 2131750537, null));
        textView.setGravity(5);
        int i2 = (uo6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, eff.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        tn4 tn4Var = new tn4(this, getContext());
        this.s = tn4Var;
        this.x = new gn(tn4Var, 320L, k93.h, 0);
        tn4Var.setTextSize(cn.M(10.0f));
        tn4Var.setTypeface(cn.o());
        tn4Var.setGravity(5);
        tn4Var.setPadding(cn.M(4.66f), 0, cn.M(4.66f), 0);
        int i3 = uo6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(tn4Var, eff.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        eo4 eo4Var = this.H;
        String M0 = uo6.M0(eo4Var.getUserConfig().p() ? 2131750538 : 2131750537, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = d7c.l8;
            i2 = eo4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        tn4 tn4Var = this.s;
        if (!z2) {
            tn4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).start();
            tn4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(k93Var).start();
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
        tn4 tn4Var = this.s;
        CharSequence m = s24.m(charSequence, tn4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !uo6.a0) {
            z2 = true;
        }
        tn4Var.c(m, z2, true);
    }
}
