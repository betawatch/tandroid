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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class li7 extends FrameLayout {
    public final int H;
    public boolean I;
    public float J;
    public final int a;
    public final boolean b;
    public final bqd c;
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
    public li7(Context context, int i, hh7 hh7Var, Runnable runnable, bqd bqdVar) {
        super(context);
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.I = false;
        this.J = -1.0f;
        this.b = i;
        int i2 = hh7Var.K1;
        this.a = i2;
        this.c = bqdVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = hh7Var.k;
        this.H = currentTime - message.date;
        this.n = hh7.E0(message);
        this.r = hh7Var.i1();
        TLRPC.Message message2 = hh7Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (messageFwdHeader = message2.fwd_from) == null) ? 0 : messageFwdHeader.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, hyg.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? wp7.w1(i2).r4.l0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : hh7.d5(hh7Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        hrd.x(this, mutate, fqd.z8, bqdVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new xn6(textView, an.M(96.0f), an.M(2.0f), bqdVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = fqd.d5;
        hrd.Y(textView, hrd.K(0.7f, i3), bqdVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, hyg.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, hyg.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        hrd.X(textView2, i3, bqdVar);
        textView2.setTextSize(1, 14.0f);
        TextView l = dd9.l(linearLayout, textView2, hyg.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = l;
        int M = an.M(20.0f);
        int i4 = fqd.X6;
        ShapeDrawable Z = fqd.Z(M, fqd.q1(0.75f, fqd.u0(i4, bqdVar)));
        drd K = hrd.K(0.75f, i4);
        l.setBackground(Z);
        hrd.j(l, Z, K, null, bqdVar);
        hrd.X(l, i3, bqdVar);
        l.setTextSize(1, 11.0f);
        l.setPadding(an.M(5.33f), an.M(2.0f), an.M(5.33f), an.M(2.33f));
        linearLayout.addView(l, hyg.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, bqd bqdVar) {
        byte b = 1;
        m91 m91Var = new m91(b, bqdVar, context, false);
        m91Var.E(fqd.u0(fqd.b5, bqdVar));
        boolean T3 = wp7.w1(i).T3();
        LinearLayout j2 = dd9.j(context, 1);
        j2.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        ti9 ti9Var = new ti9(context);
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        ti9Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        ti9Var.d();
        ti9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = an.M(80.0f);
        int i2 = fqd.xi;
        ShapeDrawable I = fqd.I(M, fqd.u0(i2, bqdVar));
        drd M2 = hrd.M(i2);
        ti9Var.setBackground(I);
        hrd.j(ti9Var, I, M2, null, bqdVar);
        j2.addView(ti9Var, hyg.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        int i3 = fqd.d5;
        hrd.X(textView, i3, bqdVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(oo6.M0(z ? 2131746611 : 2131746521, null));
        j2.addView(textView, hyg.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        hrd.X(textView2, i3, bqdVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? nee.k(wp7.w1(i).b2(Long.valueOf(j)), true) : "";
        dd9.q(null, null, z ? T3 ? 2131746607 : 2131746608 : T3 ? 2131746517 : 2131746518, new Object[]{k}, textView2);
        j2.addView(textView2, hyg.t(-1, -2, 1, 32, 9, 32, 19));
        y71 g = uwb.g(24, bqdVar, context, true);
        g.i(oo6.M0(z ? 2131746613 : 2131746523, null), false, true);
        j2.addView(g, hyg.r(-1, 48, 1));
        g.setOnClickListener(new it3(g, z, i, m91Var, runnable2, context, bqdVar));
        if (!T3) {
            ki7 ki7Var = new ki7(context, bqdVar);
            ki7Var.setGravity(17);
            ki7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            hrd.W(ki7Var, fqd.t6, bqdVar);
            ki7Var.l(" " + oo6.M0(2131746595, null) + " ", false);
            ki7Var.setTextSize(14);
            j2.addView(ki7Var, hyg.t(q28.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(an.o());
            textView3.setGravity(17);
            hrd.X(textView3, i3, bqdVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(oo6.M0(z ? 2131746610 : 2131746520, null));
            j2.addView(textView3, hyg.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            hrd.X(textView4, i3, bqdVar);
            textView4.setTextSize(1, 14.0f);
            dd9.q(null, null, z ? 2131746606 : 2131746516, new Object[]{k}, textView4);
            j2.addView(textView4, hyg.t(-1, -2, 1, 32, 9, 32, 19));
            n09 n09Var = new n09(bqdVar, context, true);
            n09Var.setOnClickListener(new w03(z, m91Var, runnable, b));
            n09Var.c(oo6.M0(z ? 2131746612 : 2131746522, null), false, false);
            j2.addView(n09Var, hyg.t(-1, 48, 1, 0, 0, 0, 4));
        }
        m91Var.Q = j2;
        m91Var.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        byte b = 8;
        if (z == 1) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (wp7.w1(this.a).r4.l0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? oo6.a0(null, null, 2131746754, oo6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? oo6.a0(null, null, 2131746753, oo6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? oo6.a0(null, null, 2131746755, oo6.D0().p0().format(new Date(j)), oo6.D0().o0().format(new Date(j))) : oo6.a0(null, null, 2131746755, oo6.D0().B0().format(new Date(j)), oo6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            } else {
                str = oo6.L(this.w);
            }
            textView.setText(str);
            return;
        }
        if (z != 2) {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            y5d y5dVar = new y5d();
            y5dVar.peer = wp7.w1(this.a).n1(this.n);
            y5dVar.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(y5dVar, new jk5(this, b));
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
            str = (i7 == i5 && i6 == i8) ? oo6.a0(null, null, 2131746763, oo6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? oo6.a0(null, null, 2131746762, oo6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? oo6.a0(null, null, 2131746764, oo6.D0().p0().format(new Date(j2)), oo6.D0().o0().format(new Date(j2))) : oo6.a0(null, null, 2131746764, oo6.D0().B0().format(new Date(j2)), oo6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        t41 t41Var;
        super.onDetachedFromWindow();
        p51 p51Var = p51.x;
        if (p51Var == null || (t41Var = p51Var.e) == null || t41Var.getParent() == null || !(p51Var.e.getParent().getParent() instanceof h41)) {
            return;
        }
        p51Var.b();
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
                this.J = textView.getPaint().measureText(textView.getText().toString()) + an.M(48.0f);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.J, an.M(144.0f));
                this.J = max;
                float max2 = Math.max(max, textView.getPaint().measureText(oo6.M0(2131746757, null)) + an.M(48.0f));
                this.J = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(oo6.M0(2131746761, null) + this.f.getPaint().measureText(oo6.M0(2131746759, null))) + an.M(64.0f));
                this.J = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(oo6.a0(null, null, 2131746758, oo6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) an.M(48.0f)));
                this.J = max4;
                int i3 = this.H;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(oo6.a0(null, null, 2131746756, oo6.D0().o0().format(new Date(currentTimeMillis)))) + an.M(48.0f));
                    this.J = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(oo6.a0(null, null, 2131746760, oo6.D0().p0().format(new Date(currentTimeMillis)), oo6.D0().o0().format(new Date(currentTimeMillis)))) + an.M(f));
                    this.J = max5;
                    this.J = Math.max(max5, textView.getPaint().measureText(oo6.a0(null, null, 2131746760, oo6.D0().B0().format(new Date(currentTimeMillis)), oo6.D0().o0().format(new Date(currentTimeMillis)))) + an.M(f));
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
