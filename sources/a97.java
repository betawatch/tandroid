// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Date;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a97 extends FrameLayout {
    public final int H;
    public boolean I;
    public float J;
    public final int a;
    public final boolean b;
    public final wue c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final long n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final Runnable y;

    /* JADX WARN: Multi-variable type inference failed */
    public a97(Context context, int i, z77 z77Var, Runnable runnable, wue wueVar) {
        super(context);
        jfc jfcVar;
        this.I = false;
        this.J = -1.0f;
        this.b = i;
        int i2 = z77Var.K1;
        this.a = i2;
        this.c = wueVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        fac facVar = z77Var.k;
        this.H = currentTime - facVar.date;
        this.n = z77.E0(facVar);
        this.r = z77Var.j1();
        fac facVar2 = z77Var.k;
        this.s = facVar2 == null ? 0 : facVar2.date;
        this.w = facVar2 == null ? 0 : facVar2.edit_date;
        this.x = (facVar2 == null || (jfcVar = facVar2.fwd_from) == null) ? 0 : jfcVar.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, g2i.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? gg7.w1(i2).r4.m0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : z77.f5(z77Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        bwe.x(this, mutate, ave.z8, wueVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new je6(textView, pm.M(96.0f), pm.M(2.0f), wueVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = ave.d5;
        bwe.Y(textView, bwe.K(0.7f, i3), wueVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, g2i.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, g2i.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        bwe.X(textView2, i3, wueVar);
        textView2.setTextSize(1, 14.0f);
        TextView l = dd8.l(linearLayout, textView2, g2i.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = l;
        int M = pm.M(20.0f);
        int i4 = ave.X6;
        ShapeDrawable Z = ave.Z(M, ave.q1(0.75f, ave.u0(i4, wueVar)));
        xve K = bwe.K(0.75f, i4);
        l.setBackground(Z);
        bwe.j(l, Z, K, null, wueVar);
        bwe.X(l, i3, wueVar);
        l.setTextSize(1, 11.0f);
        l.setPadding(pm.M(5.33f), pm.M(2.0f), pm.M(5.33f), pm.M(2.33f));
        linearLayout.addView(l, g2i.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, wue wueVar) {
        x71 x71Var = new x71(context, false, 1, wueVar, (byte) 2);
        x71Var.E(ave.u0(ave.b5, wueVar));
        boolean R3 = gg7.w1(i).R3();
        LinearLayout j2 = dd8.j(context, 1);
        j2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        d79 d79Var = new d79(context);
        d79Var.setScaleType(ImageView.ScaleType.CENTER);
        d79Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        d79Var.d();
        d79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pm.M(80.0f);
        int i2 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i2, wueVar));
        xve M2 = bwe.M(i2);
        d79Var.setBackground(I);
        bwe.j(d79Var, I, M2, null, wueVar);
        j2.addView(d79Var, g2i.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        int i3 = ave.d5;
        bwe.X(textView, i3, wueVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(rf6.M0(z ? 2131746578 : 2131746488, null));
        j2.addView(textView, g2i.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        bwe.X(textView2, i3, wueVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? iif.k(gg7.w1(i).b2(Long.valueOf(j)), true) : "";
        dd8.p(null, null, z ? R3 ? 2131746574 : 2131746575 : R3 ? 2131746484 : 2131746485, new Object[]{k}, textView2);
        j2.addView(textView2, g2i.t(-1, -2, 1, 32, 9, 32, 19));
        k61 i4 = loa.i(24, wueVar, context, true);
        i4.i(rf6.M0(z ? 2131746580 : 2131746490, null), false, true);
        j2.addView(i4, g2i.r(-1, 48, 1));
        i4.setOnClickListener(new to3(i4, z, i, x71Var, runnable2, context, wueVar));
        if (!R3) {
            z87 z87Var = new z87(context, wueVar);
            z87Var.setGravity(17);
            z87Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            bwe.W(z87Var, ave.t6, wueVar);
            z87Var.l(" " + rf6.M0(2131746562, null) + " ", false);
            z87Var.setTextSize(14);
            j2.addView(z87Var, g2i.t(ws7.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(pm.o());
            textView3.setGravity(17);
            bwe.X(textView3, i3, wueVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(rf6.M0(z ? 2131746577 : 2131746487, null));
            j2.addView(textView3, g2i.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            bwe.X(textView4, i3, wueVar);
            textView4.setTextSize(1, 14.0f);
            byte b = 1;
            dd8.p(null, null, z ? 2131746573 : 2131746483, new Object[]{k}, textView4);
            j2.addView(textView4, g2i.t(-1, -2, 1, 32, 9, 32, 19));
            xp8 xp8Var = new xp8(wueVar, context, true);
            xp8Var.setOnClickListener(new qw2(z, x71Var, runnable, b));
            xp8Var.c(rf6.M0(z ? 2131746579 : 2131746489, null), false, false);
            j2.addView(xp8Var, g2i.t(-1, 48, 1, 0, 0, 0, 4));
        }
        x71Var.Q = j2;
        x71Var.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z == 1) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (gg7.w1(this.a).r4.m0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? rf6.a0(null, null, 2131746721, rf6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? rf6.a0(null, null, 2131746720, rf6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? rf6.a0(null, null, 2131746722, rf6.D0().p0().format(new Date(j)), rf6.D0().o0().format(new Date(j))) : rf6.a0(null, null, 2131746722, rf6.D0().B0().format(new Date(j)), rf6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            } else {
                str = rf6.L(this.w);
            }
            textView.setText(str);
            return;
        }
        if (z != 2) {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            fbe fbeVar = new fbe();
            fbeVar.peer = gg7.w1(this.a).n1(this.n);
            fbeVar.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(fbeVar, new zg5(this, (byte) 7));
            return;
        }
        this.d.setAlpha(1.0f);
        this.h.setAlpha(0.0f);
        this.f.setVisibility(8);
        TextView textView2 = this.e;
        long j2 = this.x * 1000;
        try {
            Calendar calendar2 = Calendar.getInstance();
            int i5 = calendar2.get(6);
            int i6 = calendar2.get(1);
            calendar2.setTimeInMillis(j2);
            int i7 = calendar2.get(6);
            int i8 = calendar2.get(1);
            str = (i7 == i5 && i6 == i8) ? rf6.a0(null, null, 2131746730, rf6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? rf6.a0(null, null, 2131746729, rf6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? rf6.a0(null, null, 2131746731, rf6.D0().p0().format(new Date(j2)), rf6.D0().o0().format(new Date(j2))) : rf6.a0(null, null, 2131746731, rf6.D0().B0().format(new Date(j2)), rf6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        h31 h31Var;
        super.onDetachedFromWindow();
        c41 c41Var = c41.x;
        if (c41Var == null || (h31Var = c41Var.e) == null || h31Var.getParent() == null || !(c41Var.e.getParent().getParent() instanceof v21)) {
            return;
        }
        c41Var.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        View view = (View) getParent();
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (this.J < 0.0f) {
            this.J = 0.0f;
            boolean z = this.b;
            TextView textView = this.e;
            if (z) {
                this.J = textView.getPaint().measureText(textView.getText().toString()) + pm.M(48.0f);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.J, pm.M(144.0f));
                this.J = max;
                float max2 = Math.max(max, textView.getPaint().measureText(rf6.M0(2131746724, null)) + pm.M(48.0f));
                this.J = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(rf6.M0(2131746728, null) + this.f.getPaint().measureText(rf6.M0(2131746726, null))) + pm.M(64.0f));
                this.J = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(rf6.a0(null, null, 2131746725, rf6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) pm.M(48.0f)));
                this.J = max4;
                int i3 = this.H;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(rf6.a0(null, null, 2131746723, rf6.D0().o0().format(new Date(currentTimeMillis)))) + pm.M(48.0f));
                    this.J = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(rf6.a0(null, null, 2131746727, rf6.D0().p0().format(new Date(currentTimeMillis)), rf6.D0().o0().format(new Date(currentTimeMillis)))) + pm.M(f));
                    this.J = max5;
                    this.J = Math.max(max5, textView.getPaint().measureText(rf6.a0(null, null, 2131746727, rf6.D0().B0().format(new Date(currentTimeMillis)), rf6.D0().o0().format(new Date(currentTimeMillis)))) + pm.M(f));
                }
            }
        }
        int i4 = TLObject.FLAG_30;
        if (view != null && view.getWidth() > 0) {
            size = view.getWidth();
            mode = 1073741824;
        }
        float f2 = size;
        float f3 = this.J;
        if (f2 < f3 || mode == Integer.MIN_VALUE) {
            size = (int) f3;
        } else {
            i4 = mode;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, i4), i2);
    }
}
