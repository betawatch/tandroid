// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cj4 extends wl5 {
    public final /* synthetic */ nj4 E;
    public final TextView r;
    public final bj4 s;
    public int w;
    public final fm x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cj4(nj4 nj4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        ayb aybVar;
        this.E = nj4Var;
        int i = eyb.F6;
        aybVar = ((e) nj4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        gzb.X(textView, eyb.t6, nj4Var.getResourceProvider());
        textView.setText(ii6.M0(nj4Var.getUserConfig().p() ? 2131750574 : 2131750573, null));
        textView.setGravity(5);
        int i2 = (ii6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, j3f.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        bj4 bj4Var = new bj4(this, getContext());
        this.s = bj4Var;
        this.x = new fm(bj4Var, 320L, f73.h, 0);
        bj4Var.setTextSize(bm.M(10.0f));
        bj4Var.setTypeface(bm.o());
        bj4Var.setGravity(5);
        bj4Var.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        int i3 = ii6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(bj4Var, j3f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        nj4 nj4Var = this.E;
        String M0 = ii6.M0(nj4Var.getUserConfig().p() ? 2131750574 : 2131750573, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = eyb.l8;
            i2 = nj4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        bj4 bj4Var = this.s;
        if (!z2) {
            bj4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).start();
            bj4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(f73Var).start();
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
        bj4 bj4Var = this.s;
        CharSequence m = ry3.m(charSequence, bj4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !ii6.a0) {
            z2 = true;
        }
        bj4Var.c(m, z2, true);
    }
}
