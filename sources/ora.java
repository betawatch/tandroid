// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ora extends FrameLayout implements tie {
    public final wie H;
    public int I;
    public final uaa J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public wu9 a;
    public int b;
    public final cg0 c;
    public final hua d;
    public int e;
    public final TextView f;
    public boolean h;
    public sd0 n;
    public final byte r;
    public final RectF s;
    public dk6 w;
    public lj6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public ora(int i, wie wieVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.I = b6f.w0;
        this.J = new uaa(this, (byte) 3);
        this.O = "";
        this.H = wieVar;
        this.r = i;
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(21.0f));
        this.n = new sd0((wie) null);
        hua huaVar = new hua(context);
        this.d = huaVar;
        yv7.i(huaVar);
        huaVar.setTextSize(16);
        cke.W(huaVar, aje.A6, wieVar);
        huaVar.setTypeface(nm.o());
        huaVar.setGravity(ki6.a0 ? 5 : 3);
        huaVar.setScrollNonFitText(true);
        boolean z2 = ki6.a0;
        if (z) {
            addView(cg0Var, nqh.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = ki6.a0;
            addView(huaVar, nqh.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            cke.X(textView, aje.u6, wieVar);
            textView.setGravity(ki6.a0 ? 5 : 3);
            boolean z4 = ki6.a0;
            addView(textView, nqh.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(cg0Var, nqh.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = ki6.a0;
            addView(huaVar, nqh.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        ora oraVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) > 1.0E-6d || Math.abs(this.M - d2) > 1.0E-6d || TextUtils.isEmpty(this.O)) {
            this.K = true;
            oraVar = this;
            Utilities.e.b(new nra(oraVar, d, d2, (byte) 0));
        } else {
            oraVar = this;
        }
        return oraVar.O;
    }

    public final void b(xa7 xa7Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        hua huaVar = this.d;
        cg0 cg0Var = this.c;
        wie wieVar = this.H;
        TextView textView = this.f;
        if (xa7Var != null && (message = xa7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            cke.x(this, drawable, aje.Wi, wieVar, PorterDuff.Mode.MULTIPLY);
            int u0 = aje.u0(aje.cj, wieVar);
            wu9 g0 = aje.g0(nm.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            vo2 vo2Var = new vo2(g0, drawable);
            int M = nm.M(42.0f);
            int M2 = nm.M(42.0f);
            vo2Var.h = M;
            vo2Var.n = M2;
            int M3 = nm.M(24.0f);
            int M4 = nm.M(24.0f);
            vo2Var.e = M3;
            vo2Var.f = M4;
            cg0Var.setImageDrawable(vo2Var);
            huaVar.l(h50.f(huaVar, gj7.w1(this.I).E1(fj3.n(xa7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = xa7Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), nm.q.x - nm.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = xa7Var.d1();
        if (xa7.y3(xa7Var.k)) {
            d1 = xa7.G1(xa7Var.k.fwd_from.from_id);
        }
        this.I = xa7Var.K1;
        String str2 = !TextUtils.isEmpty(xa7Var.k.media.address) ? xa7Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(xa7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.I;
            if (d1 > 0) {
                qzc b2 = gj7.w1(i).b2(Long.valueOf(d1));
                if (b2 != null) {
                    this.n = new sd0(0, b2);
                    charSequence = n6f.r(b2);
                    cg0Var.g(b2, this.n);
                } else {
                    t0c t0cVar = xa7Var.k.media.geo;
                    charSequence = a(t0cVar.lat, t0cVar._long);
                    isEmpty = false;
                }
            } else {
                tub O0 = gj7.w1(i).O0(Long.valueOf(-d1));
                if (O0 != null) {
                    sd0 sd0Var = new sd0(O0);
                    this.n = sd0Var;
                    charSequence = O0.title;
                    cg0Var.g(O0, sd0Var);
                } else {
                    t0c t0cVar2 = xa7Var.k.media.geo;
                    charSequence = a(t0cVar2.lat, t0cVar2._long);
                    isEmpty = false;
                }
            }
        } else {
            f = 42.0f;
            charSequence = "";
        }
        if (TextUtils.isEmpty(charSequence)) {
            if (this.N == null) {
                SpannableString spannableString = new SpannableString("dkaraush has been here");
                this.N = spannableString;
                spannableString.setSpan(new th6(huaVar, nm.M(100.0f), 0, wieVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(xa7Var.k.media.title)) {
                charSequence = xa7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            cke.x(this, drawable2, aje.Wi, wieVar, PorterDuff.Mode.MULTIPLY);
            int u02 = aje.u0(aje.cj, wieVar);
            wu9 g02 = aje.g0(nm.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            vo2 vo2Var2 = new vo2(g02, drawable2);
            int M5 = nm.M(f);
            int M6 = nm.M(f);
            vo2Var2.h = M5;
            vo2Var2.n = M6;
            int M7 = nm.M(24.0f);
            int M8 = nm.M(24.0f);
            vo2Var2.e = M7;
            vo2Var2.f = M8;
            cg0Var.setImageDrawable(vo2Var2);
        }
        huaVar.l(charSequence, false);
        double d = xa7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(xa7Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(ki6.M0(2131748418, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(ki6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + ki6.y(distanceTo, 0, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nm.h3(this.J);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm.r(this.J);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        dk6 dk6Var = this.w;
        if (dk6Var == null) {
            lj6 lj6Var = this.x;
            if (lj6Var == null) {
                return;
            }
            TLRPC.Message message = lj6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = dk6Var.c;
            i2 = dk6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.I).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = ki6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(nm.M(13.0f), nm.M(textView != null ? 18.0f : 12.0f), nm.M(43.0f), nm.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - nm.M(43.0f), nm.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - nm.M(13.0f), nm.M(textView == null ? 42.0f : 48.0f));
            }
            wie wieVar = this.H;
            int u0 = textView == null ? aje.u0(aje.hj, wieVar) : aje.u0(aje.bj, wieVar);
            aje.f2.setColor(u0);
            aje.z2.setColor(u0);
            int alpha = aje.f2.getAlpha();
            aje.f2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, aje.f2);
            aje.f2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, aje.f2);
            aje.f2.setAlpha(alpha);
            if (!z) {
                String C = ki6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (aje.z2.measureText(C) / 2.0f), nm.M(textView != null ? 37.0f : 31.0f), aje.z2);
                return;
            }
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (aje.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = aje.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(mq1.z(2, (int) rectF.centerX(), this.P), mq1.y(2, (int) rectF.centerY(), this.P), mq1.w(2, (int) rectF.centerX(), this.P), mq1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(nm.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-nm.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(dk6 dk6Var) {
        this.w = dk6Var;
        this.I = dk6Var.e;
        cg0 cg0Var = this.c;
        cg0Var.getImageReceiver().d = this.I;
        boolean D = fj3.D(dk6Var.a);
        int i = this.I;
        hua huaVar = this.d;
        if (D) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(dk6Var.a));
            if (b2 != null) {
                this.n.p(b2);
                huaVar.l(hx2.m(0, b2.first_name, b2.last_name), false);
                cg0Var.g(b2, this.n);
                return;
            }
            return;
        }
        tub O0 = gj7.w1(i).O0(Long.valueOf(-dk6Var.a));
        if (O0 != null) {
            this.n.o(O0);
            huaVar.l(O0.title, false);
            cg0Var.g(O0, this.n);
        }
    }

    @Override // tie
    public final void updateColors() {
        int u0;
        try {
            if (this.a == null || (u0 = aje.u0(aje.cj, this.H)) == this.b) {
                return;
            }
            this.b = u0;
            aje.G1(this.a, u0, false);
            aje.G1(this.a, u0, true);
            this.a.invalidateSelf();
            cg0 cg0Var = this.c;
            if (cg0Var != null) {
                cg0Var.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
