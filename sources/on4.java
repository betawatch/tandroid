// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class on4 extends mr5 {
    public final /* synthetic */ yn4 H;
    public final TextView r;
    public final nn4 s;
    public int w;
    public final en x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public on4(yn4 yn4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        bqd bqdVar;
        this.H = yn4Var;
        int i = fqd.F6;
        bqdVar = ((e) yn4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        hrd.X(textView, fqd.t6, yn4Var.getResourceProvider());
        textView.setText(oo6.M0(yn4Var.getUserConfig().p() ? 2131750538 : 2131750537, null));
        textView.setGravity(5);
        int i2 = (oo6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, hyg.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        nn4 nn4Var = new nn4(this, getContext());
        this.s = nn4Var;
        this.x = new en(nn4Var, 320L, c93.h, 0);
        nn4Var.setTextSize(an.M(10.0f));
        nn4Var.setTypeface(an.o());
        nn4Var.setGravity(5);
        nn4Var.setPadding(an.M(4.66f), 0, an.M(4.66f), 0);
        int i3 = oo6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(nn4Var, hyg.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        yn4 yn4Var = this.H;
        String M0 = oo6.M0(yn4Var.getUserConfig().p() ? 2131750538 : 2131750537, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = fqd.l8;
            i2 = yn4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        nn4 nn4Var = this.s;
        if (!z2) {
            nn4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            c93 c93Var = c93.h;
            duration.setInterpolator(c93Var).start();
            nn4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(c93Var).start();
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
        nn4 nn4Var = this.s;
        CharSequence m = o24.m(charSequence, nn4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !oo6.a0) {
            z2 = true;
        }
        nn4Var.c(m, z2, true);
    }
}
