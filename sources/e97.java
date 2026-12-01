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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e97 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final ysb c;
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
    public e97(Context context, int i, a87 a87Var, Runnable runnable, ysb ysbVar) {
        super(context);
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i2 = a87Var.K1;
        this.a = i2;
        this.c = ysbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = a87Var.k;
        this.E = currentTime - message.date;
        this.n = a87.B0(message);
        this.r = a87Var.e1();
        TLRPC.Message message2 = a87Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (messageFwdHeader = message2.fwd_from) == null) ? 0 : messageFwdHeader.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, uxe.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? fg7.s1(i2).l4.f0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : a87.Q4(a87Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        aub.x(this, mutate, ctb.F8, ysbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new ee6(textView, gl.M(96.0f), gl.M(2.0f), ysbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = ctb.j5;
        aub.Y(textView, aub.K(0.7f, i3), ysbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, uxe.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, uxe.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        aub.X(textView2, i3, ysbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = yo8.m(linearLayout, textView2, uxe.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = gl.M(20.0f);
        int i4 = ctb.d7;
        ShapeDrawable b0 = ctb.b0(M, ctb.p1(0.75f, ctb.v0(i4, ysbVar)));
        wtb K = aub.K(0.75f, i4);
        m.setBackground(b0);
        aub.j(m, b0, K, null, ysbVar);
        aub.X(m, i3, ysbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(gl.M(5.33f), gl.M(2.0f), gl.M(5.33f), gl.M(2.33f));
        linearLayout.addView(m, uxe.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, ysb ysbVar) {
        byte b = 1;
        c71 c71Var = new c71(b, ysbVar, context, false);
        c71Var.H(ctb.v0(ctb.h5, ysbVar));
        boolean M3 = fg7.s1(i).M3();
        LinearLayout i2 = mm9.i(context, 1);
        i2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        u69 u69Var = new u69(context);
        u69Var.setScaleType(ImageView.ScaleType.CENTER);
        u69Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        u69Var.d();
        u69Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(80.0f);
        int i3 = ctb.Fi;
        ShapeDrawable K = ctb.K(M, ctb.v0(i3, ysbVar));
        wtb M2 = aub.M(i3);
        u69Var.setBackground(K);
        aub.j(u69Var, K, M2, null, ysbVar);
        i2.addView(u69Var, uxe.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        int i4 = ctb.j5;
        aub.X(textView, i4, ysbVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(ve6.M0(z ? 2131746766 : 2131746676, null));
        i2.addView(textView, uxe.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        aub.X(textView2, i4, ysbVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? ogc.k(fg7.s1(i).X1(Long.valueOf(j)), true) : "";
        mm9.q(null, null, z ? M3 ? 2131746762 : 2131746763 : M3 ? 2131746672 : 2131746673, new Object[]{k}, textView2);
        i2.addView(textView2, uxe.t(-1, -2, 1, 32, 9, 32, 19));
        o51 i5 = nsb.i(24, ysbVar, context, true);
        i5.i(ve6.M0(z ? 2131746768 : 2131746678, null), false, true);
        i2.addView(i5, uxe.r(-1, 48, 1));
        i5.setOnClickListener(new do3(i5, z, i, c71Var, runnable2, context, ysbVar));
        if (!M3) {
            d97 d97Var = new d97(context, ysbVar);
            d97Var.setGravity(17);
            d97Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            aub.W(d97Var, ctb.z6, ysbVar);
            d97Var.l(" " + ve6.M0(2131746750, null) + " ", false);
            d97Var.setTextSize(14);
            i2.addView(d97Var, uxe.t(nr7.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(gl.o());
            textView3.setGravity(17);
            aub.X(textView3, i4, ysbVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(ve6.M0(z ? 2131746765 : 2131746675, null));
            i2.addView(textView3, uxe.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            aub.X(textView4, i4, ysbVar);
            textView4.setTextSize(1, 14.0f);
            mm9.q(null, null, z ? 2131746761 : 2131746671, new Object[]{k}, textView4);
            i2.addView(textView4, uxe.t(-1, -2, 1, 32, 9, 32, 19));
            ep8 ep8Var = new ep8(ysbVar, context, true);
            ep8Var.setOnClickListener(new lx2(z, c71Var, runnable, b));
            ep8Var.c(ve6.M0(z ? 2131746767 : 2131746677, null), false, false);
            i2.addView(ep8Var, uxe.t(-1, 48, 1, 0, 0, 0, 4));
        }
        c71Var.N = i2;
        c71Var.show();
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
            if (fg7.s1(this.a).l4.f0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? ve6.a0(null, null, 2131746909, ve6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? ve6.a0(null, null, 2131746908, ve6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? ve6.a0(null, null, 2131746910, ve6.D0().p0().format(new Date(j)), ve6.D0().o0().format(new Date(j))) : ve6.a0(null, null, 2131746910, ve6.D0().B0().format(new Date(j)), ve6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            } else {
                str = ve6.L(this.w);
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
            tL_messages_getOutboxReadDate.peer = fg7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new m45(this, (byte) 10));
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
            str = (i7 == i5 && i6 == i8) ? ve6.a0(null, null, 2131746918, ve6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? ve6.a0(null, null, 2131746917, ve6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? ve6.a0(null, null, 2131746919, ve6.D0().p0().format(new Date(j2)), ve6.D0().o0().format(new Date(j2))) : ve6.a0(null, null, 2131746919, ve6.D0().B0().format(new Date(j2)), ve6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        l21 l21Var;
        super.onDetachedFromWindow();
        h31 h31Var = h31.x;
        if (h31Var == null || (l21Var = h31Var.e) == null || l21Var.getParent() == null || !(h31Var.e.getParent().getParent() instanceof z11)) {
            return;
        }
        h31Var.b();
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
                this.G = textView.getPaint().measureText(textView.getText().toString()) + gl.M(48.0f);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.G, gl.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(ve6.M0(2131746912, null)) + gl.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(ve6.M0(2131746916, null) + this.f.getPaint().measureText(ve6.M0(2131746914, null))) + gl.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(ve6.a0(null, null, 2131746913, ve6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) gl.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(ve6.a0(null, null, 2131746911, ve6.D0().o0().format(new Date(currentTimeMillis)))) + gl.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(ve6.a0(null, null, 2131746915, ve6.D0().p0().format(new Date(currentTimeMillis)), ve6.D0().o0().format(new Date(currentTimeMillis)))) + gl.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(ve6.a0(null, null, 2131746915, ve6.D0().B0().format(new Date(currentTimeMillis)), ve6.D0().o0().format(new Date(currentTimeMillis)))) + gl.M(f));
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
