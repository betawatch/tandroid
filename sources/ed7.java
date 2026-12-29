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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ed7 extends FrameLayout {
    public final int H;
    public boolean I;
    public float J;
    public final int a;
    public final boolean b;
    public final ule c;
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
    public ed7(Context context, int i, dc7 dc7Var, Runnable runnable, ule uleVar) {
        super(context);
        zhc zhcVar;
        this.I = false;
        this.J = -1.0f;
        this.b = i;
        int i2 = dc7Var.K1;
        this.a = i2;
        this.c = uleVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = dc7Var.k;
        this.H = currentTime - message.date;
        this.n = dc7.E0(message);
        this.r = dc7Var.j1();
        TLRPC.Message message2 = dc7Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (zhcVar = message2.fwd_from) == null) ? 0 : zhcVar.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, euh.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? mk7.w1(i2).r4.m0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : dc7.f5(dc7Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        ane.x(this, mutate, yle.z8, uleVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new xh6(textView, nm.M(96.0f), nm.M(2.0f), uleVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = yle.d5;
        ane.Y(textView, ane.K(0.7f, i3), uleVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, euh.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, euh.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        ane.X(textView2, i3, uleVar);
        textView2.setTextSize(1, 14.0f);
        TextView l = y69.l(linearLayout, textView2, euh.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = l;
        int M = nm.M(20.0f);
        int i4 = yle.X6;
        ShapeDrawable Z = yle.Z(M, yle.q1(0.75f, yle.u0(i4, uleVar)));
        wme K = ane.K(0.75f, i4);
        l.setBackground(Z);
        ane.j(l, Z, K, null, uleVar);
        ane.X(l, i3, uleVar);
        l.setTextSize(1, 11.0f);
        l.setPadding(nm.M(5.33f), nm.M(2.0f), nm.M(5.33f), nm.M(2.33f));
        linearLayout.addView(l, euh.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, ule uleVar) {
        byte b = 1;
        j81 j81Var = new j81(b, uleVar, context, false);
        j81Var.E(yle.u0(yle.b5, uleVar));
        boolean R3 = mk7.w1(i).R3();
        LinearLayout j2 = y69.j(context, 1);
        j2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        lc9 lc9Var = new lc9(context);
        lc9Var.setScaleType(ImageView.ScaleType.CENTER);
        lc9Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        lc9Var.d();
        lc9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = nm.M(80.0f);
        int i2 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i2, uleVar));
        wme M2 = ane.M(i2);
        lc9Var.setBackground(I);
        ane.j(lc9Var, I, M2, null, uleVar);
        j2.addView(lc9Var, euh.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        int i3 = yle.d5;
        ane.X(textView, i3, uleVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(fj6.M0(z ? 2131746578 : 2131746488, null));
        j2.addView(textView, euh.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        ane.X(textView2, i3, uleVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? faf.k(mk7.w1(i).b2(Long.valueOf(j)), true) : "";
        y69.q(null, null, z ? R3 ? 2131746574 : 2131746575 : R3 ? 2131746484 : 2131746485, new Object[]{k}, textView2);
        j2.addView(textView2, euh.t(-1, -2, 1, 32, 9, 32, 19));
        w61 h = mob.h(24, uleVar, context, true);
        h.i(fj6.M0(z ? 2131746580 : 2131746490, null), false, true);
        j2.addView(h, euh.r(-1, 48, 1));
        h.setOnClickListener(new jq3(h, z, i, j81Var, runnable2, context, uleVar));
        if (!R3) {
            dd7 dd7Var = new dd7(context, uleVar);
            dd7Var.setGravity(17);
            dd7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            ane.W(dd7Var, yle.t6, uleVar);
            dd7Var.l(" " + fj6.M0(2131746562, null) + " ", false);
            dd7Var.setTextSize(14);
            j2.addView(dd7Var, euh.t(ex7.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(nm.o());
            textView3.setGravity(17);
            ane.X(textView3, i3, uleVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(fj6.M0(z ? 2131746577 : 2131746487, null));
            j2.addView(textView3, euh.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            ane.X(textView4, i3, uleVar);
            textView4.setTextSize(1, 14.0f);
            y69.q(null, null, z ? 2131746573 : 2131746483, new Object[]{k}, textView4);
            j2.addView(textView4, euh.t(-1, -2, 1, 32, 9, 32, 19));
            uu8 uu8Var = new uu8(uleVar, context, true);
            uu8Var.setOnClickListener(new fy2(z, j81Var, runnable, b));
            uu8Var.c(fj6.M0(z ? 2131746579 : 2131746489, null), false, false);
            j2.addView(uu8Var, euh.t(-1, 48, 1, 0, 0, 0, 4));
        }
        j81Var.Q = j2;
        j81Var.show();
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
            if (mk7.w1(this.a).r4.m0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? fj6.a0(null, null, 2131746721, fj6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? fj6.a0(null, null, 2131746720, fj6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? fj6.a0(null, null, 2131746722, fj6.D0().p0().format(new Date(j)), fj6.D0().o0().format(new Date(j))) : fj6.a0(null, null, 2131746722, fj6.D0().B0().format(new Date(j)), fj6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            } else {
                str = fj6.L(this.w);
            }
            textView.setText(str);
            return;
        }
        if (z != 2) {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            e2e e2eVar = new e2e();
            e2eVar.peer = mk7.w1(this.a).n1(this.n);
            e2eVar.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(e2eVar, new yj5(this, (byte) 7));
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
            str = (i7 == i5 && i6 == i8) ? fj6.a0(null, null, 2131746730, fj6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? fj6.a0(null, null, 2131746729, fj6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? fj6.a0(null, null, 2131746731, fj6.D0().p0().format(new Date(j2)), fj6.D0().o0().format(new Date(j2))) : fj6.a0(null, null, 2131746731, fj6.D0().B0().format(new Date(j2)), fj6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        t31 t31Var;
        super.onDetachedFromWindow();
        o41 o41Var = o41.x;
        if (o41Var == null || (t31Var = o41Var.e) == null || t31Var.getParent() == null || !(o41Var.e.getParent().getParent() instanceof h31)) {
            return;
        }
        o41Var.b();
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
                this.J = textView.getPaint().measureText(textView.getText().toString()) + nm.M(48.0f);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.J, nm.M(144.0f));
                this.J = max;
                float max2 = Math.max(max, textView.getPaint().measureText(fj6.M0(2131746724, null)) + nm.M(48.0f));
                this.J = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(fj6.M0(2131746728, null) + this.f.getPaint().measureText(fj6.M0(2131746726, null))) + nm.M(64.0f));
                this.J = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(fj6.a0(null, null, 2131746725, fj6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) nm.M(48.0f)));
                this.J = max4;
                int i3 = this.H;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(fj6.a0(null, null, 2131746723, fj6.D0().o0().format(new Date(currentTimeMillis)))) + nm.M(48.0f));
                    this.J = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(fj6.a0(null, null, 2131746727, fj6.D0().p0().format(new Date(currentTimeMillis)), fj6.D0().o0().format(new Date(currentTimeMillis)))) + nm.M(f));
                    this.J = max5;
                    this.J = Math.max(max5, textView.getPaint().measureText(fj6.a0(null, null, 2131746727, fj6.D0().B0().format(new Date(currentTimeMillis)), fj6.D0().o0().format(new Date(currentTimeMillis)))) + nm.M(f));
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
