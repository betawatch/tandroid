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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tb7 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final iwb c;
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
    public tb7(Context context, int i, pa7 pa7Var, Runnable runnable, iwb iwbVar) {
        super(context);
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i2 = pa7Var.K1;
        this.a = i2;
        this.c = iwbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = pa7Var.k;
        this.E = currentTime - message.date;
        this.n = pa7.B0(message);
        this.r = pa7Var.f1();
        TLRPC.Message message2 = pa7Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (messageFwdHeader = message2.fwd_from) == null) ? 0 : messageFwdHeader.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, k1f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? xi7.s1(i2).n4.h0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : pa7.R4(pa7Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        lxb.x(this, mutate, nwb.F8, iwbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new tg6(textView, bm.M(96.0f), bm.M(2.0f), iwbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = nwb.j5;
        lxb.Y(textView, lxb.K(0.7f, i3), iwbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, k1f.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, k1f.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        lxb.X(textView2, i3, iwbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = js8.m(linearLayout, textView2, k1f.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = bm.M(20.0f);
        int i4 = nwb.d7;
        ShapeDrawable b0 = nwb.b0(M, nwb.r1(0.75f, nwb.w0(i4, iwbVar)));
        hxb K = lxb.K(0.75f, i4);
        m.setBackground(b0);
        lxb.j(m, b0, K, null, iwbVar);
        lxb.X(m, i3, iwbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(bm.M(5.33f), bm.M(2.0f), bm.M(5.33f), bm.M(2.33f));
        linearLayout.addView(m, k1f.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, iwb iwbVar) {
        byte b = 1;
        z71 z71Var = new z71(b, iwbVar, context, false);
        z71Var.H(nwb.w0(nwb.h5, iwbVar));
        boolean N3 = xi7.s1(i).N3();
        LinearLayout j2 = op9.j(context, 1);
        j2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        la9 la9Var = new la9(context);
        la9Var.setScaleType(ImageView.ScaleType.CENTER);
        la9Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        la9Var.d();
        la9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(80.0f);
        int i2 = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.w0(i2, iwbVar));
        hxb M2 = lxb.M(i2);
        la9Var.setBackground(K);
        lxb.j(la9Var, K, M2, null, iwbVar);
        j2.addView(la9Var, k1f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        int i3 = nwb.j5;
        lxb.X(textView, i3, iwbVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(kh6.M0(z ? 2131746713 : 2131746623, null));
        j2.addView(textView, k1f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        lxb.X(textView2, i3, iwbVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? bkc.k(xi7.s1(i).X1(Long.valueOf(j)), true) : "";
        op9.r(null, null, z ? N3 ? 2131746709 : 2131746710 : N3 ? 2131746619 : 2131746620, new Object[]{k}, textView2);
        j2.addView(textView2, k1f.t(-1, -2, 1, 32, 9, 32, 19));
        l61 i4 = kwb.i(24, iwbVar, context, true);
        i4.i(kh6.M0(z ? 2131746715 : 2131746625, null), false, true);
        j2.addView(i4, k1f.r(-1, 48, 1));
        i4.setOnClickListener(new hp3(i4, z, i, z71Var, runnable2, context, iwbVar));
        if (!N3) {
            sb7 sb7Var = new sb7(context, iwbVar);
            sb7Var.setGravity(17);
            sb7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            lxb.W(sb7Var, nwb.z6, iwbVar);
            sb7Var.l(" " + kh6.M0(2131746697, null) + " ", false);
            sb7Var.setTextSize(14);
            j2.addView(sb7Var, k1f.t(dv7.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(bm.o());
            textView3.setGravity(17);
            lxb.X(textView3, i3, iwbVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(kh6.M0(z ? 2131746712 : 2131746622, null));
            j2.addView(textView3, k1f.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            lxb.X(textView4, i3, iwbVar);
            textView4.setTextSize(1, 14.0f);
            op9.r(null, null, z ? 2131746708 : 2131746618, new Object[]{k}, textView4);
            j2.addView(textView4, k1f.t(-1, -2, 1, 32, 9, 32, 19));
            ps8 ps8Var = new ps8(iwbVar, context, true);
            ps8Var.setOnClickListener(new oy2(z, z71Var, runnable, b));
            ps8Var.c(kh6.M0(z ? 2131746714 : 2131746624, null), false, false);
            j2.addView(ps8Var, k1f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        z71Var.N = j2;
        z71Var.show();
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
            if (xi7.s1(this.a).n4.h0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? kh6.a0(null, null, 2131746856, kh6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? kh6.a0(null, null, 2131746855, kh6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? kh6.a0(null, null, 2131746857, kh6.D0().p0().format(new Date(j)), kh6.D0().o0().format(new Date(j))) : kh6.a0(null, null, 2131746857, kh6.D0().B0().format(new Date(j)), kh6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            } else {
                str = kh6.L(this.w);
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
            tL_messages_getOutboxReadDate.peer = xi7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new z65(this, (byte) 10));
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
            str = (i7 == i5 && i6 == i8) ? kh6.a0(null, null, 2131746865, kh6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? kh6.a0(null, null, 2131746864, kh6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? kh6.a0(null, null, 2131746866, kh6.D0().p0().format(new Date(j2)), kh6.D0().o0().format(new Date(j2))) : kh6.a0(null, null, 2131746866, kh6.D0().B0().format(new Date(j2)), kh6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            mf4.g(e2, true);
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
                float max2 = Math.max(max, textView.getPaint().measureText(kh6.M0(2131746859, null)) + bm.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(kh6.M0(2131746863, null) + this.f.getPaint().measureText(kh6.M0(2131746861, null))) + bm.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(kh6.a0(null, null, 2131746860, kh6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) bm.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(kh6.a0(null, null, 2131746858, kh6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(kh6.a0(null, null, 2131746862, kh6.D0().p0().format(new Date(currentTimeMillis)), kh6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(kh6.a0(null, null, 2131746862, kh6.D0().B0().format(new Date(currentTimeMillis)), kh6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(f));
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
