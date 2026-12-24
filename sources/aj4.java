// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class aj4 extends jm5 {
    public final /* synthetic */ kj4 E;
    public final TextView r;
    public final zi4 s;
    public int w;
    public final fm x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public aj4(kj4 kj4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        k0c k0cVar;
        this.E = kj4Var;
        int i = p0c.F6;
        k0cVar = ((e) kj4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        r1c.X(textView, p0c.t6, kj4Var.getResourceProvider());
        textView.setText(wi6.M0(kj4Var.getUserConfig().p() ? 2131750571 : 2131750570, null));
        textView.setGravity(5);
        int i2 = (wi6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, n6f.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        zi4 zi4Var = new zi4(this, getContext());
        this.s = zi4Var;
        this.x = new fm(zi4Var, 320L, a73.h, 0);
        zi4Var.setTextSize(bm.M(10.0f));
        zi4Var.setTypeface(bm.o());
        zi4Var.setGravity(5);
        zi4Var.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        int i3 = wi6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(zi4Var, n6f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        kj4 kj4Var = this.E;
        String M0 = wi6.M0(kj4Var.getUserConfig().p() ? 2131750571 : 2131750570, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = p0c.l8;
            i2 = kj4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        zi4 zi4Var = this.s;
        if (!z2) {
            zi4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).start();
            zi4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(a73Var).start();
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
        zi4 zi4Var = this.s;
        CharSequence m = sy3.m(charSequence, zi4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !wi6.a0) {
            z2 = true;
        }
        zi4Var.c(m, z2, true);
    }
}
