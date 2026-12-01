// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ah4 extends mi5 {
    public final /* synthetic */ mh4 E;
    public final TextView r;
    public final zg4 s;
    public int w;
    public final kl x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ah4(mh4 mh4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        ysb ysbVar;
        this.E = mh4Var;
        int i = ctb.L6;
        ysbVar = ((e) mh4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        aub.X(textView, ctb.z6, mh4Var.getResourceProvider());
        textView.setText(ve6.M0(mh4Var.getUserConfig().p() ? 2131750572 : 2131750571, null));
        textView.setGravity(5);
        int i2 = (ve6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, uxe.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        zg4 zg4Var = new zg4(this, getContext());
        this.s = zg4Var;
        this.x = new kl(zg4Var, 320L, q53.h, 0);
        zg4Var.setTextSize(gl.M(10.0f));
        zg4Var.setTypeface(gl.o());
        zg4Var.setGravity(5);
        zg4Var.setPadding(gl.M(4.66f), 0, gl.M(4.66f), 0);
        int i3 = ve6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(zg4Var, uxe.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        mh4 mh4Var = this.E;
        String M0 = ve6.M0(mh4Var.getUserConfig().p() ? 2131750572 : 2131750571, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = ctb.r8;
            i2 = mh4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        zg4 zg4Var = this.s;
        if (!z2) {
            zg4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).start();
            zg4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(q53Var).start();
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
        zg4 zg4Var = this.s;
        CharSequence m = zw3.m(charSequence, zg4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !ve6.a0) {
            z2 = true;
        }
        zg4Var.c(m, z2, true);
    }
}
