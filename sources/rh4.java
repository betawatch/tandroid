// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rh4 extends xi5 {
    public final /* synthetic */ yh4 H;
    public final TextView r;
    public final qh4 s;
    public int w;
    public final tm x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rh4(yh4 yh4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        wue wueVar;
        this.H = yh4Var;
        int i = ave.F6;
        wueVar = ((e) yh4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, ave.t6, yh4Var.getResourceProvider());
        textView.setText(rf6.M0(yh4Var.getUserConfig().p() ? 2131750538 : 2131750537, null));
        textView.setGravity(5);
        int i2 = (rf6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, g2i.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        qh4 qh4Var = new qh4(this, getContext());
        this.s = qh4Var;
        this.x = new tm(qh4Var, 320L, t43.h, 0);
        qh4Var.setTextSize(pm.M(10.0f));
        qh4Var.setTypeface(pm.o());
        qh4Var.setGravity(5);
        qh4Var.setPadding(pm.M(4.66f), 0, pm.M(4.66f), 0);
        int i3 = rf6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(qh4Var, g2i.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        yh4 yh4Var = this.H;
        String M0 = rf6.M0(yh4Var.getUserConfig().p() ? 2131750538 : 2131750537, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = ave.l8;
            i2 = yh4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        qh4 qh4Var = this.s;
        if (!z2) {
            qh4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            qh4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(t43Var).start();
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
        qh4 qh4Var = this.s;
        CharSequence m = wx3.m(charSequence, qh4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !rf6.a0) {
            z2 = true;
        }
        qh4Var.c(m, z2, true);
    }
}
