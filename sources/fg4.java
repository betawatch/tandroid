// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fg4 extends oh5 {
    public final /* synthetic */ qg4 E;
    public final TextView r;
    public final eg4 s;
    public int w;
    public final ll x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fg4(qg4 qg4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        trb trbVar;
        this.E = qg4Var;
        int i = xrb.L6;
        trbVar = ((e) qg4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        vsb.X(textView, xrb.z6, qg4Var.getResourceProvider());
        textView.setText(xd6.M0(qg4Var.getUserConfig().p() ? 2131750572 : 2131750571, null));
        textView.setGravity(5);
        int i2 = (xd6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, rwe.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        eg4 eg4Var = new eg4(this, getContext());
        this.s = eg4Var;
        this.x = new ll(eg4Var, 320L, v43.h, 0);
        eg4Var.setTextSize(hl.M(10.0f));
        eg4Var.setTypeface(hl.o());
        eg4Var.setGravity(5);
        eg4Var.setPadding(hl.M(4.66f), 0, hl.M(4.66f), 0);
        int i3 = xd6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(eg4Var, rwe.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        qg4 qg4Var = this.E;
        String M0 = xd6.M0(qg4Var.getUserConfig().p() ? 2131750572 : 2131750571, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = xrb.r8;
            i2 = qg4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        eg4 eg4Var = this.s;
        if (!z2) {
            eg4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).start();
            eg4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(v43Var).start();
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
        eg4 eg4Var = this.s;
        CharSequence m = bw3.m(charSequence, eg4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !xd6.a0) {
            z2 = true;
        }
        eg4Var.c(m, z2, true);
    }
}
