// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pn4 extends or5 {
    public final /* synthetic */ zn4 H;
    public final TextView r;
    public final on4 s;
    public int w;
    public final en x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pn4(zn4 zn4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        krd krdVar;
        this.H = zn4Var;
        int i = ord.F6;
        krdVar = ((e) zn4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, ord.t6, zn4Var.getResourceProvider());
        textView.setText(qo6.M0(zn4Var.getUserConfig().p() ? 2131750538 : 2131750537, null));
        textView.setGravity(5);
        int i2 = (qo6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, tzg.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        on4 on4Var = new on4(this, getContext());
        this.s = on4Var;
        this.x = new en(on4Var, 320L, d93.h, 0);
        on4Var.setTextSize(an.M(10.0f));
        on4Var.setTypeface(an.o());
        on4Var.setGravity(5);
        on4Var.setPadding(an.M(4.66f), 0, an.M(4.66f), 0);
        int i3 = qo6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(on4Var, tzg.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        zn4 zn4Var = this.H;
        String M0 = qo6.M0(zn4Var.getUserConfig().p() ? 2131750538 : 2131750537, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = ord.l8;
            i2 = zn4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        on4 on4Var = this.s;
        if (!z2) {
            on4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).start();
            on4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(d93Var).start();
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
        on4 on4Var = this.s;
        CharSequence m = p24.m(charSequence, on4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !qo6.a0) {
            z2 = true;
        }
        on4Var.c(m, z2, true);
    }
}
