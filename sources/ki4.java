// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ki4 extends vj5 {
    public final /* synthetic */ vi4 E;
    public final TextView r;
    public final ji4 s;
    public int w;
    public final yl x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ki4(vi4 vi4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        nvb nvbVar;
        this.E = vi4Var;
        int i = svb.L6;
        nvbVar = ((e) vi4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        qwb.X(textView, svb.z6, vi4Var.getResourceProvider());
        textView.setText(fg6.M0(vi4Var.getUserConfig().p() ? 2131750573 : 2131750572, null));
        textView.setGravity(5);
        int i2 = (fg6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, n0f.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        ji4 ji4Var = new ji4(this, getContext());
        this.s = ji4Var;
        this.x = new yl(ji4Var, 320L, n63.h, 0);
        ji4Var.setTextSize(ul.M(10.0f));
        ji4Var.setTypeface(ul.o());
        ji4Var.setGravity(5);
        ji4Var.setPadding(ul.M(4.66f), 0, ul.M(4.66f), 0);
        int i3 = fg6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(ji4Var, n0f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        vi4 vi4Var = this.E;
        String M0 = fg6.M0(vi4Var.getUserConfig().p() ? 2131750573 : 2131750572, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = svb.r8;
            i2 = vi4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        ji4 ji4Var = this.s;
        if (!z2) {
            ji4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).start();
            ji4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(n63Var).start();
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
        ji4 ji4Var = this.s;
        CharSequence m = yx3.m(charSequence, ji4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !fg6.a0) {
            z2 = true;
        }
        ji4Var.c(m, z2, true);
    }
}
