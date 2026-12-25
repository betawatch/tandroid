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
import org.telegram.tlgen.TLMethod_messages_getOutboxReadDate;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ui7 extends FrameLayout {
    public final int H;
    public boolean I;
    public float J;
    public final int a;
    public final boolean b;
    public final z6c c;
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
    public ui7(Context context, int i, qh7 qh7Var, Runnable runnable, z6c z6cVar) {
        super(context);
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.I = false;
        this.J = -1.0f;
        this.b = i;
        int i2 = qh7Var.K1;
        this.a = i2;
        this.c = z6cVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = qh7Var.k;
        this.H = currentTime - message.date;
        this.n = qh7.E0(message);
        this.r = qh7Var.i1();
        TLRPC.Message message2 = qh7Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (messageFwdHeader = message2.fwd_from) == null) ? 0 : messageFwdHeader.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, eff.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? cq7.w1(i2).r4.m0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : qh7.d5(qh7Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        f8c.x(this, mutate, d7c.z8, z6cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new do6(textView, cn.M(96.0f), cn.M(2.0f), z6cVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = d7c.d5;
        f8c.Y(textView, f8c.K(0.7f, i3), z6cVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, eff.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, eff.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        f8c.X(textView2, i3, z6cVar);
        textView2.setTextSize(1, 14.0f);
        TextView l = hd9.l(linearLayout, textView2, eff.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = l;
        int M = cn.M(20.0f);
        int i4 = d7c.X6;
        ShapeDrawable Z = d7c.Z(M, d7c.q1(0.75f, d7c.u0(i4, z6cVar)));
        b8c K = f8c.K(0.75f, i4);
        l.setBackground(Z);
        f8c.j(l, Z, K, null, z6cVar);
        f8c.X(l, i3, z6cVar);
        l.setTextSize(1, 11.0f);
        l.setPadding(cn.M(5.33f), cn.M(2.0f), cn.M(5.33f), cn.M(2.33f));
        linearLayout.addView(l, eff.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, z6c z6cVar) {
        byte b = 1;
        r91 r91Var = new r91(b, z6cVar, context, false);
        r91Var.F(d7c.u0(d7c.b5, z6cVar));
        boolean S3 = cq7.w1(i).S3();
        LinearLayout j2 = hd9.j(context, 1);
        j2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        yi9 yi9Var = new yi9(context);
        yi9Var.setScaleType(ImageView.ScaleType.CENTER);
        yi9Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        yi9Var.d();
        yi9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cn.M(80.0f);
        int i2 = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.u0(i2, z6cVar));
        b8c M2 = f8c.M(i2);
        yi9Var.setBackground(I);
        f8c.j(yi9Var, I, M2, null, z6cVar);
        j2.addView(yi9Var, eff.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        int i3 = d7c.d5;
        f8c.X(textView, i3, z6cVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(uo6.M0(z ? 2131746611 : 2131746521, null));
        j2.addView(textView, eff.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        f8c.X(textView2, i3, z6cVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? lvc.k(cq7.w1(i).b2(Long.valueOf(j)), true) : "";
        hd9.q(null, null, z ? S3 ? 2131746607 : 2131746608 : S3 ? 2131746517 : 2131746518, new Object[]{k}, textView2);
        j2.addView(textView2, eff.t(-1, -2, 1, 32, 9, 32, 19));
        d81 g = bxb.g(24, z6cVar, context, true);
        g.i(uo6.M0(z ? 2131746613 : 2131746523, null), false, true);
        j2.addView(g, eff.r(-1, 48, 1));
        g.setOnClickListener(new ot3(g, z, i, r91Var, runnable2, context, z6cVar));
        if (!S3) {
            ti7 ti7Var = new ti7(context, z6cVar);
            ti7Var.setGravity(17);
            ti7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            f8c.W(ti7Var, d7c.t6, z6cVar);
            ti7Var.l(" " + uo6.M0(2131746595, null) + " ", false);
            ti7Var.setTextSize(14);
            j2.addView(ti7Var, eff.t(v28.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(cn.o());
            textView3.setGravity(17);
            f8c.X(textView3, i3, z6cVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(uo6.M0(z ? 2131746610 : 2131746520, null));
            j2.addView(textView3, eff.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            f8c.X(textView4, i3, z6cVar);
            textView4.setTextSize(1, 14.0f);
            hd9.q(null, null, z ? 2131746606 : 2131746516, new Object[]{k}, textView4);
            j2.addView(textView4, eff.t(-1, -2, 1, 32, 9, 32, 19));
            r09 r09Var = new r09(z6cVar, context, true);
            r09Var.setOnClickListener(new d13(z, r91Var, runnable, b));
            r09Var.c(uo6.M0(z ? 2131746612 : 2131746522, null), false, false);
            j2.addView(r09Var, eff.t(-1, 48, 1, 0, 0, 0, 4));
        }
        r91Var.Q = j2;
        r91Var.show();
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
            if (cq7.w1(this.a).r4.m0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? uo6.a0(null, null, 2131746754, uo6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? uo6.a0(null, null, 2131746753, uo6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? uo6.a0(null, null, 2131746755, uo6.D0().p0().format(new Date(j)), uo6.D0().o0().format(new Date(j))) : uo6.a0(null, null, 2131746755, uo6.D0().B0().format(new Date(j)), uo6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            } else {
                str = uo6.L(this.w);
            }
            textView.setText(str);
            return;
        }
        if (z != 2) {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLMethod_messages_getOutboxReadDate tLMethod_messages_getOutboxReadDate = new TLMethod_messages_getOutboxReadDate();
            tLMethod_messages_getOutboxReadDate.peer = cq7.w1(this.a).n1(this.n);
            tLMethod_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getOutboxReadDate, new qk5(this, b));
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
            str = (i7 == i5 && i6 == i8) ? uo6.a0(null, null, 2131746763, uo6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? uo6.a0(null, null, 2131746762, uo6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? uo6.a0(null, null, 2131746764, uo6.D0().p0().format(new Date(j2)), uo6.D0().o0().format(new Date(j2))) : uo6.a0(null, null, 2131746764, uo6.D0().B0().format(new Date(j2)), uo6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        y41 y41Var;
        super.onDetachedFromWindow();
        u51 u51Var = u51.x;
        if (u51Var == null || (y41Var = u51Var.e) == null || y41Var.getParent() == null || !(u51Var.e.getParent().getParent() instanceof m41)) {
            return;
        }
        u51Var.b();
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
                this.J = textView.getPaint().measureText(textView.getText().toString()) + cn.M(48.0f);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.J, cn.M(144.0f));
                this.J = max;
                float max2 = Math.max(max, textView.getPaint().measureText(uo6.M0(2131746757, null)) + cn.M(48.0f));
                this.J = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(uo6.M0(2131746761, null) + this.f.getPaint().measureText(uo6.M0(2131746759, null))) + cn.M(64.0f));
                this.J = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(uo6.a0(null, null, 2131746758, uo6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) cn.M(48.0f)));
                this.J = max4;
                int i3 = this.H;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(uo6.a0(null, null, 2131746756, uo6.D0().o0().format(new Date(currentTimeMillis)))) + cn.M(48.0f));
                    this.J = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(uo6.a0(null, null, 2131746760, uo6.D0().p0().format(new Date(currentTimeMillis)), uo6.D0().o0().format(new Date(currentTimeMillis)))) + cn.M(f));
                    this.J = max5;
                    this.J = Math.max(max5, textView.getPaint().measureText(uo6.a0(null, null, 2131746760, uo6.D0().B0().format(new Date(currentTimeMillis)), uo6.D0().o0().format(new Date(currentTimeMillis)))) + cn.M(f));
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
