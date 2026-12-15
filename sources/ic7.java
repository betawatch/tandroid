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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ic7 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final cyb c;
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
    public ic7(Context context, int i, db7 db7Var, Runnable runnable, cyb cybVar) {
        super(context);
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i2 = db7Var.K1;
        this.a = i2;
        this.c = cybVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = db7Var.k;
        this.E = currentTime - message.date;
        this.n = db7.B0(message);
        this.r = db7Var.f1();
        TLRPC.Message message2 = db7Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (messageFwdHeader = message2.fwd_from) == null) ? 0 : messageFwdHeader.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, l3f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? oj7.s1(i2).n4.h0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : db7.T4(db7Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        izb.x(this, mutate, gyb.z8, cybVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new th6(textView, bm.M(96.0f), bm.M(2.0f), cybVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = gyb.d5;
        izb.Y(textView, izb.K(0.7f, i3), cybVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, l3f.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, l3f.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        izb.X(textView2, i3, cybVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = ft8.m(linearLayout, textView2, l3f.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = bm.M(20.0f);
        int i4 = gyb.X6;
        ShapeDrawable Y = gyb.Y(M, gyb.p1(0.75f, gyb.u0(i4, cybVar)));
        ezb K = izb.K(0.75f, i4);
        m.setBackground(Y);
        izb.j(m, Y, K, null, cybVar);
        izb.X(m, i3, cybVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(bm.M(5.33f), bm.M(2.0f), bm.M(5.33f), bm.M(2.33f));
        linearLayout.addView(m, l3f.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, cyb cybVar) {
        byte b = 1;
        c81 c81Var = new c81(b, cybVar, context, false);
        c81Var.H(gyb.u0(gyb.b5, cybVar));
        boolean N3 = oj7.s1(i).N3();
        LinearLayout i2 = ss9.i(context, 1);
        i2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        jb9 jb9Var = new jb9(context);
        jb9Var.setScaleType(ImageView.ScaleType.CENTER);
        jb9Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        jb9Var.d();
        jb9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(80.0f);
        int i3 = gyb.xi;
        ShapeDrawable H = gyb.H(M, gyb.u0(i3, cybVar));
        ezb M2 = izb.M(i3);
        jb9Var.setBackground(H);
        izb.j(jb9Var, H, M2, null, cybVar);
        i2.addView(jb9Var, l3f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        int i4 = gyb.d5;
        izb.X(textView, i4, cybVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(ki6.M0(z ? 2131746689 : 2131746599, null));
        i2.addView(textView, l3f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        izb.X(textView2, i4, cybVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? wlc.k(oj7.s1(i).X1(Long.valueOf(j)), true) : "";
        ss9.q(null, null, z ? N3 ? 2131746685 : 2131746686 : N3 ? 2131746595 : 2131746596, new Object[]{k}, textView2);
        i2.addView(textView2, l3f.t(-1, -2, 1, 32, 9, 32, 19));
        o61 i5 = n4c.i(24, cybVar, context, true);
        i5.i(ki6.M0(z ? 2131746691 : 2131746601, null), false, true);
        i2.addView(i5, l3f.r(-1, 48, 1));
        i5.setOnClickListener(new vp3(i5, z, i, c81Var, runnable2, context, cybVar));
        if (!N3) {
            hc7 hc7Var = new hc7(context, cybVar);
            hc7Var.setGravity(17);
            hc7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            izb.W(hc7Var, gyb.t6, cybVar);
            hc7Var.l(" " + ki6.M0(2131746673, null) + " ", false);
            hc7Var.setTextSize(14);
            i2.addView(hc7Var, l3f.t(uv7.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(bm.o());
            textView3.setGravity(17);
            izb.X(textView3, i4, cybVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(ki6.M0(z ? 2131746688 : 2131746598, null));
            i2.addView(textView3, l3f.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            izb.X(textView4, i4, cybVar);
            textView4.setTextSize(1, 14.0f);
            ss9.q(null, null, z ? 2131746684 : 2131746594, new Object[]{k}, textView4);
            i2.addView(textView4, l3f.t(-1, -2, 1, 32, 9, 32, 19));
            lt8 lt8Var = new lt8(cybVar, context, true);
            lt8Var.setOnClickListener(new yy2(z, c81Var, runnable, b));
            lt8Var.c(ki6.M0(z ? 2131746690 : 2131746600, null), false, false);
            i2.addView(lt8Var, l3f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        c81Var.N = i2;
        c81Var.show();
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
            if (oj7.s1(this.a).n4.h0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? ki6.a0(null, null, 2131746832, ki6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? ki6.a0(null, null, 2131746831, ki6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? ki6.a0(null, null, 2131746833, ki6.D0().p0().format(new Date(j)), ki6.D0().o0().format(new Date(j))) : ki6.a0(null, null, 2131746833, ki6.D0().B0().format(new Date(j)), ki6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            } else {
                str = ki6.L(this.w);
            }
            textView.setText(str);
            return;
        }
        if (z != 2) {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = oj7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new u75(this, (byte) 10));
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
            str = (i7 == i5 && i6 == i8) ? ki6.a0(null, null, 2131746841, ki6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? ki6.a0(null, null, 2131746840, ki6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? ki6.a0(null, null, 2131746842, ki6.D0().p0().format(new Date(j2)), ki6.D0().o0().format(new Date(j2))) : ki6.a0(null, null, 2131746842, ki6.D0().B0().format(new Date(j2)), ki6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        i31 i31Var;
        super.onDetachedFromWindow();
        e41 e41Var = e41.x;
        if (e41Var == null || (i31Var = e41Var.e) == null || i31Var.getParent() == null || !(e41Var.e.getParent().getParent() instanceof w21)) {
            return;
        }
        e41Var.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        View view = (View) getParent();
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (this.G < 0.0f) {
            this.G = 0.0f;
            boolean z = this.b;
            TextView textView = this.e;
            if (z) {
                this.G = textView.getPaint().measureText(textView.getText().toString()) + bm.M(48.0f);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.G, bm.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(ki6.M0(2131746835, null)) + bm.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(ki6.M0(2131746839, null) + this.f.getPaint().measureText(ki6.M0(2131746837, null))) + bm.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(ki6.a0(null, null, 2131746836, ki6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) bm.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(ki6.a0(null, null, 2131746834, ki6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(ki6.a0(null, null, 2131746838, ki6.D0().p0().format(new Date(currentTimeMillis)), ki6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(ki6.a0(null, null, 2131746838, ki6.D0().B0().format(new Date(currentTimeMillis)), ki6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(f));
                }
            }
        }
        int i4 = TLObject.FLAG_30;
        if (view != null && view.getWidth() > 0) {
            size = view.getWidth();
            mode = 1073741824;
        }
        float f2 = size;
        float f3 = this.G;
        if (f2 < f3 || mode == Integer.MIN_VALUE) {
            size = (int) f3;
        } else {
            i4 = mode;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, i4), i2);
    }
}
