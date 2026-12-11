// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mi4 extends yk5 {
    public final /* synthetic */ yi4 E;
    public final TextView r;
    public final li4 s;
    public int w;
    public final em x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mi4(yi4 yi4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        ewb ewbVar;
        this.E = yi4Var;
        int i = jwb.L6;
        ewbVar = ((e) yi4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        hxb.X(textView, jwb.z6, yi4Var.getResourceProvider());
        textView.setText(jh6.M0(yi4Var.getUserConfig().p() ? 2131750574 : 2131750573, null));
        textView.setGravity(5);
        int i2 = (jh6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, b1f.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        li4 li4Var = new li4(this, getContext());
        this.s = li4Var;
        this.x = new em(li4Var, 320L, r63.h, 0);
        li4Var.setTextSize(am.M(10.0f));
        li4Var.setTypeface(am.o());
        li4Var.setGravity(5);
        li4Var.setPadding(am.M(4.66f), 0, am.M(4.66f), 0);
        int i3 = jh6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(li4Var, b1f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        yi4 yi4Var = this.E;
        String M0 = jh6.M0(yi4Var.getUserConfig().p() ? 2131750574 : 2131750573, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = jwb.r8;
            i2 = yi4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        li4 li4Var = this.s;
        if (!z2) {
            li4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).start();
            li4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(r63Var).start();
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
        li4 li4Var = this.s;
        CharSequence m = ay3.m(charSequence, li4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !jh6.a0) {
            z2 = true;
        }
        li4Var.c(m, z2, true);
    }
}
