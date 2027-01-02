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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m67 extends FrameLayout {
    public final int H;
    public boolean I;
    public float J;
    public final int a;
    public final boolean b;
    public final ave c;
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
    public m67(Context context, int i, n57 n57Var, Runnable runnable, ave aveVar) {
        super(context);
        cec cecVar;
        this.I = false;
        this.J = -1.0f;
        this.b = i;
        int i2 = n57Var.K1;
        this.a = i2;
        this.c = aveVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        a9c a9cVar = n57Var.k;
        this.H = currentTime - a9cVar.date;
        this.n = n57.E0(a9cVar);
        this.r = n57Var.j1();
        a9c a9cVar2 = n57Var.k;
        this.s = a9cVar2 == null ? 0 : a9cVar2.date;
        this.w = a9cVar2 == null ? 0 : a9cVar2.edit_date;
        this.x = (a9cVar2 == null || (cecVar = a9cVar2.fwd_from) == null) ? 0 : cecVar.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, f2i.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? rd7.w1(i2).r4.m0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : n57.f5(n57Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        fwe.x(this, mutate, eve.z8, aveVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new hc6(textView, pm.M(96.0f), pm.M(2.0f), aveVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = eve.d5;
        fwe.Y(textView, fwe.K(0.7f, i3), aveVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, f2i.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, f2i.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        fwe.X(textView2, i3, aveVar);
        textView2.setTextSize(1, 14.0f);
        TextView i4 = dja.i(linearLayout, textView2, f2i.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = i4;
        int M = pm.M(20.0f);
        int i5 = eve.X6;
        ShapeDrawable Z = eve.Z(M, eve.q1(0.75f, eve.u0(i5, aveVar)));
        bwe K = fwe.K(0.75f, i5);
        i4.setBackground(Z);
        fwe.j(i4, Z, K, null, aveVar);
        fwe.X(i4, i3, aveVar);
        i4.setTextSize(1, 11.0f);
        i4.setPadding(pm.M(5.33f), pm.M(2.0f), pm.M(5.33f), pm.M(2.33f));
        linearLayout.addView(i4, f2i.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, ave aveVar) {
        r71 r71Var = new r71(context, false, 1, aveVar, (byte) 2);
        r71Var.E(eve.u0(eve.b5, aveVar));
        boolean R3 = rd7.w1(i).R3();
        LinearLayout j2 = s98.j(context, 1);
        j2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        p39 p39Var = new p39(context);
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        p39Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        p39Var.d();
        p39Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pm.M(80.0f);
        int i2 = eve.xi;
        ShapeDrawable I = eve.I(M, eve.u0(i2, aveVar));
        bwe M2 = fwe.M(i2);
        p39Var.setBackground(I);
        fwe.j(p39Var, I, M2, null, aveVar);
        j2.addView(p39Var, f2i.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        int i3 = eve.d5;
        fwe.X(textView, i3, aveVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(md6.M0(z ? 2131746578 : 2131746488, null));
        j2.addView(textView, f2i.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        fwe.X(textView2, i3, aveVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? hif.k(rd7.w1(i).b2(Long.valueOf(j)), true) : "";
        s98.p(null, null, z ? R3 ? 2131746574 : 2131746575 : R3 ? 2131746484 : 2131746485, new Object[]{k}, textView2);
        j2.addView(textView2, f2i.t(-1, -2, 1, 32, 9, 32, 19));
        e61 g = dja.g(24, aveVar, context, true);
        g.i(md6.M0(z ? 2131746580 : 2131746490, null), false, true);
        j2.addView(g, f2i.r(-1, 48, 1));
        g.setOnClickListener(new jn3(g, z, i, r71Var, runnable2, context, aveVar));
        if (!R3) {
            l67 l67Var = new l67(context, aveVar);
            l67Var.setGravity(17);
            l67Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            fwe.W(l67Var, eve.t6, aveVar);
            l67Var.l(" " + md6.M0(2131746562, null) + " ", false);
            l67Var.setTextSize(14);
            j2.addView(l67Var, f2i.t(jq7.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(pm.o());
            textView3.setGravity(17);
            fwe.X(textView3, i3, aveVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(md6.M0(z ? 2131746577 : 2131746487, null));
            j2.addView(textView3, f2i.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            fwe.X(textView4, i3, aveVar);
            textView4.setTextSize(1, 14.0f);
            byte b = 1;
            s98.p(null, null, z ? 2131746573 : 2131746483, new Object[]{k}, textView4);
            j2.addView(textView4, f2i.t(-1, -2, 1, 32, 9, 32, 19));
            xm8 xm8Var = new xm8(aveVar, context, true);
            xm8Var.setOnClickListener(new sv2(z, r71Var, runnable, b));
            xm8Var.c(md6.M0(z ? 2131746579 : 2131746489, null), false, false);
            j2.addView(xm8Var, f2i.t(-1, 48, 1, 0, 0, 0, 4));
        }
        r71Var.Q = j2;
        r71Var.show();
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
            if (rd7.w1(this.a).r4.m0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? md6.a0(null, null, 2131746721, md6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? md6.a0(null, null, 2131746720, md6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? md6.a0(null, null, 2131746722, md6.D0().p0().format(new Date(j)), md6.D0().o0().format(new Date(j))) : md6.a0(null, null, 2131746722, md6.D0().B0().format(new Date(j)), md6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            } else {
                str = md6.L(this.w);
            }
            textView.setText(str);
            return;
        }
        if (z != 2) {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            kbe kbeVar = new kbe();
            kbeVar.peer = rd7.w1(this.a).n1(this.n);
            kbeVar.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(kbeVar, new df5(this, (byte) 7));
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
            str = (i7 == i5 && i6 == i8) ? md6.a0(null, null, 2131746730, md6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? md6.a0(null, null, 2131746729, md6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? md6.a0(null, null, 2131746731, md6.D0().p0().format(new Date(j2)), md6.D0().o0().format(new Date(j2))) : md6.a0(null, null, 2131746731, md6.D0().B0().format(new Date(j2)), md6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        c31 c31Var;
        super.onDetachedFromWindow();
        w31 w31Var = w31.x;
        if (w31Var == null || (c31Var = w31Var.e) == null || c31Var.getParent() == null || !(w31Var.e.getParent().getParent() instanceof q21)) {
            return;
        }
        w31Var.b();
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
                float max2 = Math.max(max, textView.getPaint().measureText(md6.M0(2131746724, null)) + pm.M(48.0f));
                this.J = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(md6.M0(2131746728, null) + this.f.getPaint().measureText(md6.M0(2131746726, null))) + pm.M(64.0f));
                this.J = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(md6.a0(null, null, 2131746725, md6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) pm.M(48.0f)));
                this.J = max4;
                int i3 = this.H;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(md6.a0(null, null, 2131746723, md6.D0().o0().format(new Date(currentTimeMillis)))) + pm.M(48.0f));
                    this.J = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(md6.a0(null, null, 2131746727, md6.D0().p0().format(new Date(currentTimeMillis)), md6.D0().o0().format(new Date(currentTimeMillis)))) + pm.M(f));
                    this.J = max5;
                    this.J = Math.max(max5, textView.getPaint().measureText(md6.a0(null, null, 2131746727, md6.D0().B0().format(new Date(currentTimeMillis)), md6.D0().o0().format(new Date(currentTimeMillis)))) + pm.M(f));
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
