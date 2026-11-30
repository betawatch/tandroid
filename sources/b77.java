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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b77 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final kqb c;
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
    public b77(Context context, int i, y57 y57Var, Runnable runnable, kqb kqbVar) {
        super(context);
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i2 = y57Var.K1;
        this.a = i2;
        this.c = kqbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = y57Var.k;
        this.E = currentTime - message.date;
        this.n = y57.B0(message);
        this.r = y57Var.e1();
        TLRPC.Message message2 = y57Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (messageFwdHeader = message2.fwd_from) == null) ? 0 : messageFwdHeader.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, que.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? ce7.s1(i2).l4.f0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : y57.Q4(y57Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        nrb.x(this, mutate, pqb.F8, kqbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new cc6(textView, gl.M(96.0f), gl.M(2.0f), kqbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = pqb.j5;
        nrb.Y(textView, nrb.K(0.7f, i3), kqbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, que.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, que.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        nrb.X(textView2, i3, kqbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = km8.m(linearLayout, textView2, que.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = gl.M(20.0f);
        int i4 = pqb.d7;
        ShapeDrawable b0 = pqb.b0(M, pqb.p1(0.75f, pqb.v0(i4, kqbVar)));
        jrb K = nrb.K(0.75f, i4);
        m.setBackground(b0);
        nrb.j(m, b0, K, null, kqbVar);
        nrb.X(m, i3, kqbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(gl.M(5.33f), gl.M(2.0f), gl.M(5.33f), gl.M(2.33f));
        linearLayout.addView(m, que.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, kqb kqbVar) {
        byte b = 1;
        r61 r61Var = new r61(b, kqbVar, context, false);
        r61Var.K(pqb.v0(pqb.h5, kqbVar));
        boolean M3 = ce7.s1(i).M3();
        LinearLayout j2 = ck9.j(context, 1);
        j2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        m49 m49Var = new m49(context);
        m49Var.setScaleType(ImageView.ScaleType.CENTER);
        m49Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        m49Var.d();
        m49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(80.0f);
        int i2 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.v0(i2, kqbVar));
        jrb M2 = nrb.M(i2);
        m49Var.setBackground(K);
        nrb.j(m49Var, K, M2, null, kqbVar);
        j2.addView(m49Var, que.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        int i3 = pqb.j5;
        nrb.X(textView, i3, kqbVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(sc6.M0(z ? 2131746766 : 2131746676, null));
        j2.addView(textView, que.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        nrb.X(textView2, i3, kqbVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? cec.k(ce7.s1(i).X1(Long.valueOf(j)), true) : "";
        ck9.r(null, null, z ? M3 ? 2131746762 : 2131746763 : M3 ? 2131746672 : 2131746673, new Object[]{k}, textView2);
        j2.addView(textView2, que.t(-1, -2, 1, 32, 9, 32, 19));
        d51 i4 = mqb.i(24, kqbVar, context, true);
        i4.i(sc6.M0(z ? 2131746768 : 2131746678, null), false, true);
        j2.addView(i4, que.r(-1, 48, 1));
        i4.setOnClickListener(new hn3(i4, z, i, r61Var, runnable2, context, kqbVar));
        if (!M3) {
            a77 a77Var = new a77(context, kqbVar);
            a77Var.setGravity(17);
            a77Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            nrb.W(a77Var, pqb.z6, kqbVar);
            a77Var.l(" " + sc6.M0(2131746750, null) + " ", false);
            a77Var.setTextSize(14);
            j2.addView(a77Var, que.t(ep7.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(gl.o());
            textView3.setGravity(17);
            nrb.X(textView3, i3, kqbVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(sc6.M0(z ? 2131746765 : 2131746675, null));
            j2.addView(textView3, que.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            nrb.X(textView4, i3, kqbVar);
            textView4.setTextSize(1, 14.0f);
            ck9.r(null, null, z ? 2131746761 : 2131746671, new Object[]{k}, textView4);
            j2.addView(textView4, que.t(-1, -2, 1, 32, 9, 32, 19));
            rm8 rm8Var = new rm8(kqbVar, context, true);
            rm8Var.setOnClickListener(new qw2(z, r61Var, runnable, b));
            rm8Var.c(sc6.M0(z ? 2131746767 : 2131746677, null), false, false);
            j2.addView(rm8Var, que.t(-1, 48, 1, 0, 0, 0, 4));
        }
        r61Var.O = j2;
        r61Var.show();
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
            if (ce7.s1(this.a).l4.f0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? sc6.a0(null, null, 2131746909, sc6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? sc6.a0(null, null, 2131746908, sc6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? sc6.a0(null, null, 2131746910, sc6.D0().p0().format(new Date(j)), sc6.D0().o0().format(new Date(j))) : sc6.a0(null, null, 2131746910, sc6.D0().B0().format(new Date(j)), sc6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            } else {
                str = sc6.L(this.w);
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
            tL_messages_getOutboxReadDate.peer = ce7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new t25(this, (byte) 10));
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
            str = (i7 == i5 && i6 == i8) ? sc6.a0(null, null, 2131746918, sc6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? sc6.a0(null, null, 2131746917, sc6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? sc6.a0(null, null, 2131746919, sc6.D0().p0().format(new Date(j2)), sc6.D0().o0().format(new Date(j2))) : sc6.a0(null, null, 2131746919, sc6.D0().B0().format(new Date(j2)), sc6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        a21 a21Var;
        super.onDetachedFromWindow();
        w21 w21Var = w21.x;
        if (w21Var == null || (a21Var = w21Var.e) == null || a21Var.getParent() == null || !(w21Var.e.getParent().getParent() instanceof o11)) {
            return;
        }
        w21Var.b();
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
                float max2 = Math.max(max, textView.getPaint().measureText(sc6.M0(2131746912, null)) + gl.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(sc6.M0(2131746916, null) + this.f.getPaint().measureText(sc6.M0(2131746914, null))) + gl.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(sc6.a0(null, null, 2131746913, sc6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) gl.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(sc6.a0(null, null, 2131746911, sc6.D0().o0().format(new Date(currentTimeMillis)))) + gl.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(sc6.a0(null, null, 2131746915, sc6.D0().p0().format(new Date(currentTimeMillis)), sc6.D0().o0().format(new Date(currentTimeMillis)))) + gl.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(sc6.a0(null, null, 2131746915, sc6.D0().B0().format(new Date(currentTimeMillis)), sc6.D0().o0().format(new Date(currentTimeMillis)))) + gl.M(f));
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
