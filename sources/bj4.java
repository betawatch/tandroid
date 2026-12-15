// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bj4 extends vl5 {
    public final /* synthetic */ mj4 E;
    public final TextView r;
    public final aj4 s;
    public int w;
    public final fm x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bj4(mj4 mj4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        yxb yxbVar;
        this.E = mj4Var;
        int i = cyb.F6;
        yxbVar = ((e) mj4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        ezb.X(textView, cyb.t6, mj4Var.getResourceProvider());
        textView.setText(hi6.M0(mj4Var.getUserConfig().p() ? 2131750574 : 2131750573, null));
        textView.setGravity(5);
        int i2 = (hi6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, h3f.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        aj4 aj4Var = new aj4(this, getContext());
        this.s = aj4Var;
        this.x = new fm(aj4Var, 320L, f73.h, 0);
        aj4Var.setTextSize(bm.M(10.0f));
        aj4Var.setTypeface(bm.o());
        aj4Var.setGravity(5);
        aj4Var.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        int i3 = hi6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(aj4Var, h3f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        mj4 mj4Var = this.E;
        String M0 = hi6.M0(mj4Var.getUserConfig().p() ? 2131750574 : 2131750573, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = cyb.l8;
            i2 = mj4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        aj4 aj4Var = this.s;
        if (!z2) {
            aj4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).start();
            aj4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(f73Var).start();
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
        aj4 aj4Var = this.s;
        CharSequence m = qy3.m(charSequence, aj4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !hi6.a0) {
            z2 = true;
        }
        aj4Var.c(m, z2, true);
    }
}
