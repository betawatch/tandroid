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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oa7 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final nvb c;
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
    public oa7(Context context, int i, k97 k97Var, Runnable runnable, nvb nvbVar) {
        super(context);
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i2 = k97Var.K1;
        this.a = i2;
        this.c = nvbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = k97Var.k;
        this.E = currentTime - message.date;
        this.n = k97.B0(message);
        this.r = k97Var.f1();
        TLRPC.Message message2 = k97Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (messageFwdHeader = message2.fwd_from) == null) ? 0 : messageFwdHeader.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, n0f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? qh7.s1(i2).n4.h0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : k97.R4(k97Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        qwb.x(this, mutate, svb.F8, nvbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new of6(textView, ul.M(96.0f), ul.M(2.0f), nvbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = svb.j5;
        qwb.Y(textView, qwb.K(0.7f, i3), nvbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, n0f.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, n0f.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        qwb.X(textView2, i3, nvbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = er8.m(linearLayout, textView2, n0f.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = ul.M(20.0f);
        int i4 = svb.d7;
        ShapeDrawable b0 = svb.b0(M, svb.r1(0.75f, svb.w0(i4, nvbVar)));
        mwb K = qwb.K(0.75f, i4);
        m.setBackground(b0);
        qwb.j(m, b0, K, null, nvbVar);
        qwb.X(m, i3, nvbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(ul.M(5.33f), ul.M(2.0f), ul.M(5.33f), ul.M(2.33f));
        linearLayout.addView(m, n0f.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, nvb nvbVar) {
        byte b = 1;
        u71 u71Var = new u71(b, nvbVar, context, false);
        u71Var.G(svb.w0(svb.h5, nvbVar));
        boolean N3 = qh7.s1(i).N3();
        LinearLayout j2 = to9.j(context, 1);
        j2.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        g99 g99Var = new g99(context);
        g99Var.setScaleType(ImageView.ScaleType.CENTER);
        g99Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        g99Var.d();
        g99Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ul.M(80.0f);
        int i2 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i2, nvbVar));
        mwb M2 = qwb.M(i2);
        g99Var.setBackground(K);
        qwb.j(g99Var, K, M2, null, nvbVar);
        j2.addView(g99Var, n0f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        int i3 = svb.j5;
        qwb.X(textView, i3, nvbVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(fg6.M0(z ? 2131746722 : 2131746632, null));
        j2.addView(textView, n0f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        qwb.X(textView2, i3, nvbVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? ijc.k(qh7.s1(i).X1(Long.valueOf(j)), true) : "";
        to9.r(null, null, z ? N3 ? 2131746718 : 2131746719 : N3 ? 2131746628 : 2131746629, new Object[]{k}, textView2);
        j2.addView(textView2, n0f.t(-1, -2, 1, 32, 9, 32, 19));
        g61 i4 = pvb.i(24, nvbVar, context, true);
        i4.i(fg6.M0(z ? 2131746724 : 2131746634, null), false, true);
        j2.addView(i4, n0f.r(-1, 48, 1));
        i4.setOnClickListener(new ep3(i4, z, i, u71Var, runnable2, context, nvbVar));
        if (!N3) {
            na7 na7Var = new na7(context, nvbVar);
            na7Var.setGravity(17);
            na7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            qwb.W(na7Var, svb.z6, nvbVar);
            na7Var.l(" " + fg6.M0(2131746706, null) + " ", false);
            na7Var.setTextSize(14);
            j2.addView(na7Var, n0f.t(yt7.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(ul.o());
            textView3.setGravity(17);
            qwb.X(textView3, i3, nvbVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(fg6.M0(z ? 2131746721 : 2131746631, null));
            j2.addView(textView3, n0f.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            qwb.X(textView4, i3, nvbVar);
            textView4.setTextSize(1, 14.0f);
            to9.r(null, null, z ? 2131746717 : 2131746627, new Object[]{k}, textView4);
            j2.addView(textView4, n0f.t(-1, -2, 1, 32, 9, 32, 19));
            kr8 kr8Var = new kr8(nvbVar, context, true);
            kr8Var.setOnClickListener(new jy2(z, u71Var, runnable, b));
            kr8Var.c(fg6.M0(z ? 2131746723 : 2131746633, null), false, false);
            j2.addView(kr8Var, n0f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        u71Var.N = j2;
        u71Var.show();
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
            if (qh7.s1(this.a).n4.h0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? fg6.a0(null, null, 2131746865, fg6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? fg6.a0(null, null, 2131746864, fg6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? fg6.a0(null, null, 2131746866, fg6.D0().p0().format(new Date(j)), fg6.D0().o0().format(new Date(j))) : fg6.a0(null, null, 2131746866, fg6.D0().B0().format(new Date(j)), fg6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    if4.g(e, true);
                }
            } else {
                str = fg6.L(this.w);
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
            tL_messages_getOutboxReadDate.peer = qh7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new v55(this, (byte) 10));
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
            str = (i7 == i5 && i6 == i8) ? fg6.a0(null, null, 2131746874, fg6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? fg6.a0(null, null, 2131746873, fg6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? fg6.a0(null, null, 2131746875, fg6.D0().p0().format(new Date(j2)), fg6.D0().o0().format(new Date(j2))) : fg6.a0(null, null, 2131746875, fg6.D0().B0().format(new Date(j2)), fg6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            if4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        d31 d31Var;
        super.onDetachedFromWindow();
        z31 z31Var = z31.x;
        if (z31Var == null || (d31Var = z31Var.e) == null || d31Var.getParent() == null || !(z31Var.e.getParent().getParent() instanceof r21)) {
            return;
        }
        z31Var.b();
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
                this.G = textView.getPaint().measureText(textView.getText().toString()) + ul.M(48.0f);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.G, ul.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(fg6.M0(2131746868, null)) + ul.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(fg6.M0(2131746872, null) + this.f.getPaint().measureText(fg6.M0(2131746870, null))) + ul.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(fg6.a0(null, null, 2131746869, fg6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) ul.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(fg6.a0(null, null, 2131746867, fg6.D0().o0().format(new Date(currentTimeMillis)))) + ul.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(fg6.a0(null, null, 2131746871, fg6.D0().p0().format(new Date(currentTimeMillis)), fg6.D0().o0().format(new Date(currentTimeMillis)))) + ul.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(fg6.a0(null, null, 2131746871, fg6.D0().B0().format(new Date(currentTimeMillis)), fg6.D0().o0().format(new Date(currentTimeMillis)))) + ul.M(f));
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
