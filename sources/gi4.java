// default package

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gi4 extends pj5 {
    public final /* synthetic */ ri4 E;
    public final TextView r;
    public final fi4 s;
    public int w;
    public final tl x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gi4(ri4 ri4Var, Context context) {
        super(context, r2, 22, 15, false, r6);
        hvb hvbVar;
        this.E = ri4Var;
        int i = lvb.L6;
        hvbVar = ((e) ri4Var).resourceProvider;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        jwb.X(textView, lvb.z6, ri4Var.getResourceProvider());
        textView.setText(ag6.M0(ri4Var.getUserConfig().p() ? 2131750572 : 2131750571, null));
        textView.setGravity(5);
        int i2 = (ag6.a0 ? 3 : 5) | 48;
        float f = this.b;
        addView(textView, j0f.d(-1, -1.0f, i2, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        fi4 fi4Var = new fi4(this, getContext());
        this.s = fi4Var;
        this.x = new tl(fi4Var, 320L, j63.h, 0);
        fi4Var.setTextSize(pl.M(10.0f));
        fi4Var.setTypeface(pl.o());
        fi4Var.setGravity(5);
        fi4Var.setPadding(pl.M(4.66f), 0, pl.M(4.66f), 0);
        int i3 = ag6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(fi4Var, j0f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        ri4 ri4Var = this.E;
        String M0 = ag6.M0(ri4Var.getUserConfig().p() ? 2131750572 : 2131750571, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i2 = 0;
        boolean z2 = i < 0;
        if (!z2) {
            int[] iArr = lvb.r8;
            i2 = ri4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i2;
        fi4 fi4Var = this.s;
        if (!z2) {
            fi4Var.setEmojiColor(i2);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator duration = textView.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(320L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).start();
            fi4Var.animate().alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(j63Var).start();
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
        fi4 fi4Var = this.s;
        CharSequence m = ux3.m(charSequence, fi4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !ag6.a0) {
            z2 = true;
        }
        fi4Var.c(m, z2, true);
    }
}
