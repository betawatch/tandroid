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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n1b extends FrameLayout implements ypd {
    public final bqd H;
    public int I;
    public final mj7 J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public f3a a;
    public int b;
    public final vg0 c;
    public final j4b d;
    public int e;
    public final TextView f;
    public boolean h;
    public je0 n;
    public final byte r;
    public final RectF s;
    public iq6 w;
    public qp6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public n1b(int i, bqd bqdVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.I = aee.w0;
        this.J = new mj7(this, (byte) 29);
        this.O = "";
        this.H = bqdVar;
        this.r = i;
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(21.0f));
        this.n = new je0((bqd) null);
        j4b j4bVar = new j4b(context);
        this.d = j4bVar;
        q28.i(j4bVar);
        j4bVar.setTextSize(16);
        hrd.W(j4bVar, fqd.A6, bqdVar);
        j4bVar.setTypeface(an.o());
        j4bVar.setGravity(oo6.a0 ? 5 : 3);
        j4bVar.setScrollNonFitText(true);
        boolean z2 = oo6.a0;
        if (z) {
            addView(vg0Var, hyg.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = oo6.a0;
            addView(j4bVar, hyg.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            hrd.X(textView, fqd.u6, bqdVar);
            textView.setGravity(oo6.a0 ? 5 : 3);
            boolean z4 = oo6.a0;
            addView(textView, hyg.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(vg0Var, hyg.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = oo6.a0;
            addView(j4bVar, hyg.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        n1b n1bVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) > 1.0E-6d || Math.abs(this.M - d2) > 1.0E-6d || TextUtils.isEmpty(this.O)) {
            this.K = true;
            n1bVar = this;
            Utilities.e.b(new m1b(n1bVar, d, d2, (byte) 0));
        } else {
            n1bVar = this;
        }
        return n1bVar.O;
    }

    public final void b(hh7 hh7Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        j4b j4bVar = this.d;
        vg0 vg0Var = this.c;
        bqd bqdVar = this.H;
        TextView textView = this.f;
        if (hh7Var != null && (message = hh7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            hrd.x(this, drawable, fqd.Wi, bqdVar, PorterDuff.Mode.MULTIPLY);
            int u0 = fqd.u0(fqd.cj, bqdVar);
            f3a g0 = fqd.g0(an.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            jr2 jr2Var = new jr2(g0, drawable);
            int M = an.M(42.0f);
            int M2 = an.M(42.0f);
            jr2Var.h = M;
            jr2Var.n = M2;
            int M3 = an.M(24.0f);
            int M4 = an.M(24.0f);
            jr2Var.e = M3;
            jr2Var.f = M4;
            vg0Var.setImageDrawable(jr2Var);
            j4bVar.l(w50.f(j4bVar, wp7.w1(this.I).E1(cm3.n(hh7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = hh7Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), an.q.x - an.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = hh7Var.d1();
        if (hh7.x3(hh7Var.k)) {
            d1 = hh7.F1(hh7Var.k.fwd_from.from_id);
        }
        this.I = hh7Var.K1;
        String str2 = !TextUtils.isEmpty(hh7Var.k.media.address) ? hh7Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(hh7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.I;
            if (d1 > 0) {
                TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(d1));
                if (b2 != null) {
                    this.n = new je0(0, b2);
                    charSequence = nee.r(b2);
                    vg0Var.g(b2, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = hh7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-d1));
                if (O0 != null) {
                    je0 je0Var = new je0(O0);
                    this.n = je0Var;
                    charSequence = O0.title;
                    vg0Var.g(O0, je0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = hh7Var.k.media.geo;
                    charSequence = a(geoPoint2.lat, geoPoint2._long);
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
                spannableString.setSpan(new xn6(j4bVar, an.M(100.0f), 0, bqdVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(hh7Var.k.media.title)) {
                charSequence = hh7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            hrd.x(this, drawable2, fqd.Wi, bqdVar, PorterDuff.Mode.MULTIPLY);
            int u02 = fqd.u0(fqd.cj, bqdVar);
            f3a g02 = fqd.g0(an.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            jr2 jr2Var2 = new jr2(g02, drawable2);
            int M5 = an.M(f);
            int M6 = an.M(f);
            jr2Var2.h = M5;
            jr2Var2.n = M6;
            int M7 = an.M(24.0f);
            int M8 = an.M(24.0f);
            jr2Var2.e = M7;
            jr2Var2.f = M8;
            vg0Var.setImageDrawable(jr2Var2);
        }
        j4bVar.l(charSequence, false);
        double d = hh7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(hh7Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(oo6.M0(2131748418, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(oo6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + oo6.y(distanceTo, 0, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        an.h3(this.J);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an.r(this.J);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        iq6 iq6Var = this.w;
        if (iq6Var == null) {
            qp6 qp6Var = this.x;
            if (qp6Var == null) {
                return;
            }
            TLRPC.Message message = qp6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = iq6Var.c;
            i2 = iq6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.I).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = oo6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(an.M(13.0f), an.M(textView != null ? 18.0f : 12.0f), an.M(43.0f), an.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - an.M(43.0f), an.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - an.M(13.0f), an.M(textView == null ? 42.0f : 48.0f));
            }
            bqd bqdVar = this.H;
            int u0 = textView == null ? fqd.u0(fqd.hj, bqdVar) : fqd.u0(fqd.bj, bqdVar);
            fqd.f2.setColor(u0);
            fqd.z2.setColor(u0);
            int alpha = fqd.f2.getAlpha();
            fqd.f2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, fqd.f2);
            fqd.f2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, fqd.f2);
            fqd.f2.setAlpha(alpha);
            if (!z) {
                String C = oo6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (fqd.z2.measureText(C) / 2.0f), an.M(textView != null ? 37.0f : 31.0f), fqd.z2);
                return;
            }
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (fqd.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = fqd.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(wr1.z(2, (int) rectF.centerX(), this.P), wr1.y(2, (int) rectF.centerY(), this.P), wr1.w(2, (int) rectF.centerX(), this.P), wr1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(an.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-an.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(iq6 iq6Var) {
        this.w = iq6Var;
        this.I = iq6Var.e;
        vg0 vg0Var = this.c;
        vg0Var.getImageReceiver().d = this.I;
        boolean D = cm3.D(iq6Var.a);
        int i = this.I;
        j4b j4bVar = this.d;
        if (D) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(iq6Var.a));
            if (b2 != null) {
                this.n.q(b2);
                j4bVar.l(a03.m(0, b2.first_name, b2.last_name), false);
                vg0Var.g(b2, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-iq6Var.a));
        if (O0 != null) {
            this.n.p(O0);
            j4bVar.l(O0.title, false);
            vg0Var.g(O0, this.n);
        }
    }

    @Override // ypd
    public final void updateColors() {
        int u0;
        try {
            if (this.a == null || (u0 = fqd.u0(fqd.cj, this.H)) == this.b) {
                return;
            }
            this.b = u0;
            fqd.G1(this.a, u0, false);
            fqd.G1(this.a, u0, true);
            this.a.invalidateSelf();
            vg0 vg0Var = this.c;
            if (vg0Var != null) {
                vg0Var.invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
