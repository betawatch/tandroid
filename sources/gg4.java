// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gg4 extends fh5 {
    public final /* synthetic */ rg4 E;
    public final TextView r;
    public final fg4 s;
    public int w;
    public final lm x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gg4(rg4 rg4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        wqb wqbVar;
        this.E = rg4Var;
        int i = brb.L6;
        wqbVar = ((e) rg4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        asb.X(textView, brb.z6, rg4Var.getResourceProvider());
        textView.setText(nd6.M0(rg4Var.getUserConfig().p() ? 2131750548 : 2131750547, null));
        textView.setGravity(5);
        int i2 = (nd6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, dve.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        fg4 fg4Var = new fg4(this, getContext());
        this.s = fg4Var;
        this.x = new lm(fg4Var, 320L, r53.h, 0);
        fg4Var.setTextSize(hm.L(10.0f));
        fg4Var.setTypeface(hm.o());
        fg4Var.setGravity(5);
        fg4Var.setPadding(hm.L(4.66f), 0, hm.L(4.66f), 0);
        int i3 = nd6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(fg4Var, dve.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        rg4 rg4Var = this.E;
        String M0 = nd6.M0(rg4Var.getUserConfig().p() ? 2131750548 : 2131750547, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = brb.r8;
            i2 = rg4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        fg4 fg4Var = this.s;
        if (!z2) {
            fg4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).start();
            fg4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(r53Var).start();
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
        fg4 fg4Var = this.s;
        CharSequence m = uw3.m(charSequence, fg4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !nd6.a0) {
            z2 = true;
        }
        fg4Var.c(m, z2, true);
    }
}
