// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pkb extends d01 {
    public final n09 k1;
    public boolean l1;
    public final boolean m1;
    public mo3 n1;
    public final ubb o1;

    /* JADX WARN: Multi-variable type inference failed */
    public pkb(Context context, float f, int i, bqd bqdVar) {
        super(1, bqdVar, context, false);
        this.o1 = new ubb((Object) this, (byte) 12);
        this.m1 = i;
        k65 k65Var = new k65(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = an.M(80.0f);
        int i2 = fqd.xi;
        ShapeDrawable I = fqd.I(M, fqd.v0(null, i2, false));
        drd M2 = hrd.M(i2);
        imageView.setBackground(I);
        hrd.j(imageView, I, M2, null, null);
        imageView.setImageResource(R.drawable.large_stealth);
        k65Var.addView(imageView, hyg.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        k65Var.addView(linearLayout, hyg.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        rw2.t(textView, 1, 20.0f);
        g09.y(textView, fqd.A6, bqdVar, null, 2131744331);
        linearLayout.addView(textView, hyg.r(-2, -2, 1));
        j4b j4bVar = new j4b(getContext());
        j4bVar.setTextSize(14);
        j4bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        j4bVar.setMaxLines(100);
        hrd.W(j4bVar, fqd.s6, bqdVar);
        if (aee.h(this.a).p()) {
            j4bVar.l(oo6.M0(2131744336, null), false);
        } else {
            j4bVar.l(oo6.M0(2131744332, null), false);
        }
        linearLayout.addView(j4bVar, hyg.t(-2, -2, 1, 36, 10, 36, 0));
        ya1 ya1Var = new ya1(this, getContext());
        ((ImageView) ya1Var.d).setImageResource(R.drawable.msg_stealth_5min);
        ((TextView) ya1Var.b).setText(oo6.M0(2131748953, null));
        ((TextView) ya1Var.c).setText(oo6.M0(2131748952, null));
        linearLayout.addView(ya1Var, hyg.t(-1, -2, 0, 0, 20, 0, 0));
        ya1 ya1Var2 = new ya1(this, getContext());
        ((ImageView) ya1Var2.d).setImageResource(R.drawable.msg_stealth_25min);
        ((TextView) ya1Var2.b).setText(oo6.M0(2131748960, null));
        ((TextView) ya1Var2.c).setText(oo6.M0(2131748959, null));
        linearLayout.addView(ya1Var2, hyg.t(-1, -2, 0, 0, 10, 0, 0));
        n09 n09Var = new n09(an.M(8.0f), bqdVar, context, true);
        this.k1 = n09Var;
        n09Var.P = false;
        n09Var.r.getDrawable().E = false;
        n09Var.setIcon(R.raw.unlock_icon);
        y4h.a(n09Var);
        TLRPC.User f2 = aee.h(this.a).f();
        if (f2.premium) {
            A0(false);
        } else {
            n09Var.setIcon(R.raw.unlock_icon);
            n09Var.b(oo6.M0(2131743300, null), new nsa(this, (byte) 15), false);
        }
        linearLayout.addView(n09Var, hyg.t(-1, 48, 80, 14, 24, 14, 16));
        this.Q = k65Var;
        n09Var.setOnClickListener(new ac3(this, f2, i, bqdVar));
    }

    public static void z0() {
        e R = LaunchActivity.R();
        w51 w51Var = R.getLastStoryViewer() != null ? new w51(R.getLastStoryViewer().s, R.getLastStoryViewer().H) : w51.Y();
        if (w51Var != null) {
            String M0 = oo6.M0(2131744334, null);
            String M02 = oo6.M0(2131744333, null);
            l51 l51Var = new l51(w51Var.X(), w51Var.c);
            l51Var.a.setImageResource(R.drawable.msg_stories_stealth2);
            l51Var.b.setText(M0);
            TextView textView = l51Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            w51Var.b(l51Var, 5000).j();
        }
    }

    public final void A0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = wp7.w1(this.a).S1().B;
        n09 n09Var = this.k1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.l1 = true;
                n09Var.c(oo6.M0(2131744335, null), true, z);
                hrd.U(n09Var.r, fqd.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                n09Var.c(oo6.a0("AvailableIn", null, 2131753714, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                l09 l09Var = n09Var.r;
                drd g = hrd.g(fqd.Bi, q28.I1);
                hrd.m(l09Var, g.a, -1, 1, g.d, null);
                ubb ubbVar = this.o1;
                an.r(ubbVar);
                an.i3(ubbVar, 1000L);
                return;
            }
        }
        boolean z2 = this.m1;
        if (!z2) {
            n09Var.c(oo6.M0(2131751069, null), true, z);
        } else if (z2) {
            n09Var.c(oo6.M0(2131751068, null), true, z);
        }
        hrd.U(n09Var.r, fqd.Bi, null);
    }
}
