// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oi4 extends zk5 {
    public final /* synthetic */ zi4 E;
    public final TextView r;
    public final ni4 s;
    public int w;
    public final fm x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oi4(zi4 zi4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        iwb iwbVar;
        this.E = zi4Var;
        int i = nwb.L6;
        iwbVar = ((e) zi4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        lxb.X(textView, nwb.z6, zi4Var.getResourceProvider());
        textView.setText(kh6.M0(zi4Var.getUserConfig().p() ? 2131750573 : 2131750572, null));
        textView.setGravity(5);
        int i2 = (kh6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, k1f.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        ni4 ni4Var = new ni4(this, getContext());
        this.s = ni4Var;
        this.x = new fm(ni4Var, 320L, t63.h, 0);
        ni4Var.setTextSize(bm.M(10.0f));
        ni4Var.setTypeface(bm.o());
        ni4Var.setGravity(5);
        ni4Var.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        int i3 = kh6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(ni4Var, k1f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        zi4 zi4Var = this.E;
        String M0 = kh6.M0(zi4Var.getUserConfig().p() ? 2131750573 : 2131750572, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = nwb.r8;
            i2 = zi4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        ni4 ni4Var = this.s;
        if (!z2) {
            ni4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).start();
            ni4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(t63Var).start();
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
        ni4 ni4Var = this.s;
        CharSequence m = dy3.m(charSequence, ni4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !kh6.a0) {
            z2 = true;
        }
        ni4Var.c(m, z2, true);
    }
}
