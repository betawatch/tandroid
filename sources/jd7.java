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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jd7 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final k0c c;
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
    public jd7(Context context, int i, fc7 fc7Var, Runnable runnable, k0c k0cVar) {
        super(context);
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i2 = fc7Var.K1;
        this.a = i2;
        this.c = k0cVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = fc7Var.k;
        this.E = currentTime - message.date;
        this.n = fc7.E0(message);
        this.r = fc7Var.i1();
        TLRPC.Message message2 = fc7Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (messageFwdHeader = message2.fwd_from) == null) ? 0 : messageFwdHeader.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, n6f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? pk7.u1(i2).n4.m0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : fc7.b5(fc7Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        r1c.x(this, mutate, p0c.z8, k0cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new fi6(textView, bm.M(96.0f), bm.M(2.0f), k0cVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = p0c.d5;
        r1c.Y(textView, r1c.K(0.7f, i3), k0cVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, n6f.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, n6f.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        r1c.X(textView2, i3, k0cVar);
        textView2.setTextSize(1, 14.0f);
        TextView j = nu9.j(linearLayout, textView2, n6f.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = j;
        int M = bm.M(20.0f);
        int i4 = p0c.X6;
        ShapeDrawable Z = p0c.Z(M, p0c.p1(0.75f, p0c.u0(i4, k0cVar)));
        n1c K = r1c.K(0.75f, i4);
        j.setBackground(Z);
        r1c.j(j, Z, K, null, k0cVar);
        r1c.X(j, i3, k0cVar);
        j.setTextSize(1, 11.0f);
        j.setPadding(bm.M(5.33f), bm.M(2.0f), bm.M(5.33f), bm.M(2.33f));
        linearLayout.addView(j, n6f.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, k0c k0cVar) {
        byte b = 1;
        z71 z71Var = new z71(b, k0cVar, context, false);
        z71Var.G(p0c.u0(p0c.b5, k0cVar));
        boolean P3 = pk7.u1(i).P3();
        LinearLayout i2 = nu9.i(context, 1);
        i2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        fd9 fd9Var = new fd9(context);
        fd9Var.setScaleType(ImageView.ScaleType.CENTER);
        fd9Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        fd9Var.d();
        fd9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(80.0f);
        int i3 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.u0(i3, k0cVar));
        n1c M2 = r1c.M(i3);
        fd9Var.setBackground(I);
        r1c.j(fd9Var, I, M2, null, k0cVar);
        i2.addView(fd9Var, n6f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        int i4 = p0c.d5;
        r1c.X(textView, i4, k0cVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(wi6.M0(z ? 2131746639 : 2131746549, null));
        i2.addView(textView, n6f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        r1c.X(textView2, i4, k0cVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? moc.k(pk7.u1(i).Z1(Long.valueOf(j)), true) : "";
        nu9.r(null, null, z ? P3 ? 2131746635 : 2131746636 : P3 ? 2131746545 : 2131746546, new Object[]{k}, textView2);
        i2.addView(textView2, n6f.t(-1, -2, 1, 32, 9, 32, 19));
        l61 i5 = m0c.i(24, k0cVar, context, true);
        i5.i(wi6.M0(z ? 2131746641 : 2131746551, null), false, true);
        i2.addView(i5, n6f.r(-1, 48, 1));
        i5.setOnClickListener(new yp3(i5, z, i, z71Var, runnable2, context, k0cVar));
        if (!P3) {
            id7 id7Var = new id7(context, k0cVar);
            id7Var.setGravity(17);
            id7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            r1c.W(id7Var, p0c.t6, k0cVar);
            id7Var.l(" " + wi6.M0(2131746623, null) + " ", false);
            id7Var.setTextSize(14);
            i2.addView(id7Var, n6f.t(xw7.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(bm.o());
            textView3.setGravity(17);
            r1c.X(textView3, i4, k0cVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(wi6.M0(z ? 2131746638 : 2131746548, null));
            i2.addView(textView3, n6f.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            r1c.X(textView4, i4, k0cVar);
            textView4.setTextSize(1, 14.0f);
            nu9.r(null, null, z ? 2131746634 : 2131746544, new Object[]{k}, textView4);
            i2.addView(textView4, n6f.t(-1, -2, 1, 32, 9, 32, 19));
            cv8 cv8Var = new cv8(k0cVar, context, true);
            cv8Var.setOnClickListener(new vy2(z, z71Var, runnable, b));
            cv8Var.c(wi6.M0(z ? 2131746640 : 2131746550, null), false, false);
            i2.addView(cv8Var, n6f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        z71Var.N = i2;
        z71Var.show();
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
            if (pk7.u1(this.a).n4.m0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? wi6.a0(null, null, 2131746782, wi6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? wi6.a0(null, null, 2131746781, wi6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? wi6.a0(null, null, 2131746783, wi6.D0().p0().format(new Date(j)), wi6.D0().o0().format(new Date(j))) : wi6.a0(null, null, 2131746783, wi6.D0().B0().format(new Date(j)), wi6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            } else {
                str = wi6.L(this.w);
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
            tLMethod_messages_getOutboxReadDate.peer = pk7.u1(this.a).l1(this.n);
            tLMethod_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getOutboxReadDate, new ef5(this, b));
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
            str = (i7 == i5 && i6 == i8) ? wi6.a0(null, null, 2131746791, wi6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? wi6.a0(null, null, 2131746790, wi6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? wi6.a0(null, null, 2131746792, wi6.D0().p0().format(new Date(j2)), wi6.D0().o0().format(new Date(j2))) : wi6.a0(null, null, 2131746792, wi6.D0().B0().format(new Date(j2)), wi6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        f31 f31Var;
        super.onDetachedFromWindow();
        b41 b41Var = b41.x;
        if (b41Var == null || (f31Var = b41Var.e) == null || f31Var.getParent() == null || !(b41Var.e.getParent().getParent() instanceof t21)) {
            return;
        }
        b41Var.b();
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
                float max2 = Math.max(max, textView.getPaint().measureText(wi6.M0(2131746785, null)) + bm.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(wi6.M0(2131746789, null) + this.f.getPaint().measureText(wi6.M0(2131746787, null))) + bm.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(wi6.a0(null, null, 2131746786, wi6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) bm.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(wi6.a0(null, null, 2131746784, wi6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(wi6.a0(null, null, 2131746788, wi6.D0().p0().format(new Date(currentTimeMillis)), wi6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(wi6.a0(null, null, 2131746788, wi6.D0().B0().format(new Date(currentTimeMillis)), wi6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(f));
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
