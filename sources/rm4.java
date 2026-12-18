// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rm4 extends qq5 {
    public final /* synthetic */ bn4 H;
    public final TextView r;
    public final qm4 s;
    public int w;
    public final gm x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rm4(bn4 bn4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        f6c f6cVar;
        this.H = bn4Var;
        int i = j6c.F6;
        f6cVar = ((e) bn4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        m7c.X(textView, j6c.t6, bn4Var.getResourceProvider());
        textView.setText(on6.M0(bn4Var.getUserConfig().p() ? 2131750574 : 2131750573, null));
        textView.setGravity(5);
        int i2 = (on6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, zdf.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        qm4 qm4Var = new qm4(this, getContext());
        this.s = qm4Var;
        this.x = new gm(qm4Var, 320L, i83.h, 0);
        qm4Var.setTextSize(cm.M(10.0f));
        qm4Var.setTypeface(cm.o());
        qm4Var.setGravity(5);
        qm4Var.setPadding(cm.M(4.66f), 0, cm.M(4.66f), 0);
        int i3 = on6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(qm4Var, zdf.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        bn4 bn4Var = this.H;
        String M0 = on6.M0(bn4Var.getUserConfig().p() ? 2131750574 : 2131750573, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = j6c.l8;
            i2 = bn4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        qm4 qm4Var = this.s;
        if (!z2) {
            qm4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).start();
            qm4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(i83Var).start();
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
        qm4 qm4Var = this.s;
        CharSequence m = m14.m(charSequence, qm4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !on6.a0) {
            z2 = true;
        }
        qm4Var.c(m, z2, true);
    }
}
