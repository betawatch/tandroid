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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m2b extends FrameLayout implements hrd {
    public final krd H;
    public int I;
    public final ak7 J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public e4a a;
    public int b;
    public final vg0 c;
    public final i5b d;
    public int e;
    public final TextView f;
    public boolean h;
    public je0 n;
    public final byte r;
    public final RectF s;
    public kq6 w;
    public sp6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public m2b(int i, krd krdVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.I = mfe.w0;
        this.J = new ak7(this, (byte) 29);
        this.O = "";
        this.H = krdVar;
        this.r = i;
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(21.0f));
        this.n = new je0((krd) null);
        i5b i5bVar = new i5b(context);
        this.d = i5bVar;
        e38.i(i5bVar);
        i5bVar.setTextSize(16);
        qsd.W(i5bVar, ord.A6, krdVar);
        i5bVar.setTypeface(an.o());
        i5bVar.setGravity(qo6.a0 ? 5 : 3);
        i5bVar.setScrollNonFitText(true);
        boolean z2 = qo6.a0;
        if (z) {
            addView(vg0Var, tzg.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = qo6.a0;
            addView(i5bVar, tzg.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            qsd.X(textView, ord.u6, krdVar);
            textView.setGravity(qo6.a0 ? 5 : 3);
            boolean z4 = qo6.a0;
            addView(textView, tzg.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(vg0Var, tzg.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = qo6.a0;
            addView(i5bVar, tzg.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        m2b m2bVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) > 1.0E-6d || Math.abs(this.M - d2) > 1.0E-6d || TextUtils.isEmpty(this.O)) {
            this.K = true;
            m2bVar = this;
            Utilities.e.b(new l2b(m2bVar, d, d2, (byte) 0));
        } else {
            m2bVar = this;
        }
        return m2bVar.O;
    }

    public final void b(vh7 vh7Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        i5b i5bVar = this.d;
        vg0 vg0Var = this.c;
        krd krdVar = this.H;
        TextView textView = this.f;
        if (vh7Var != null && (message = vh7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            qsd.x(this, drawable, ord.Wi, krdVar, PorterDuff.Mode.MULTIPLY);
            int u0 = ord.u0(ord.cj, krdVar);
            e4a g0 = ord.g0(an.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            kr2 kr2Var = new kr2(g0, drawable);
            int M = an.M(42.0f);
            int M2 = an.M(42.0f);
            kr2Var.h = M;
            kr2Var.n = M2;
            int M3 = an.M(24.0f);
            int M4 = an.M(24.0f);
            kr2Var.e = M3;
            kr2Var.f = M4;
            vg0Var.setImageDrawable(kr2Var);
            i5bVar.l(w50.f(i5bVar, kq7.w1(this.I).E1(dm3.n(vh7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = vh7Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), an.q.x - an.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = vh7Var.d1();
        if (vh7.x3(vh7Var.k)) {
            d1 = vh7.F1(vh7Var.k.fwd_from.from_id);
        }
        this.I = vh7Var.K1;
        String str2 = !TextUtils.isEmpty(vh7Var.k.media.address) ? vh7Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(vh7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.I;
            if (d1 > 0) {
                TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(d1));
                if (b2 != null) {
                    this.n = new je0(0, b2);
                    charSequence = zfe.r(b2);
                    vg0Var.g(b2, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = vh7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-d1));
                if (O0 != null) {
                    je0 je0Var = new je0(O0);
                    this.n = je0Var;
                    charSequence = O0.title;
                    vg0Var.g(O0, je0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = vh7Var.k.media.geo;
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
                spannableString.setSpan(new zn6(i5bVar, an.M(100.0f), 0, krdVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(vh7Var.k.media.title)) {
                charSequence = vh7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            qsd.x(this, drawable2, ord.Wi, krdVar, PorterDuff.Mode.MULTIPLY);
            int u02 = ord.u0(ord.cj, krdVar);
            e4a g02 = ord.g0(an.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            kr2 kr2Var2 = new kr2(g02, drawable2);
            int M5 = an.M(f);
            int M6 = an.M(f);
            kr2Var2.h = M5;
            kr2Var2.n = M6;
            int M7 = an.M(24.0f);
            int M8 = an.M(24.0f);
            kr2Var2.e = M7;
            kr2Var2.f = M8;
            vg0Var.setImageDrawable(kr2Var2);
        }
        i5bVar.l(charSequence, false);
        double d = vh7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(vh7Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(qo6.M0(2131748418, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(qo6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + qo6.y(distanceTo, 0, null));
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
        kq6 kq6Var = this.w;
        if (kq6Var == null) {
            sp6 sp6Var = this.x;
            if (sp6Var == null) {
                return;
            }
            TLRPC.Message message = sp6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = kq6Var.c;
            i2 = kq6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.I).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = qo6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(an.M(13.0f), an.M(textView != null ? 18.0f : 12.0f), an.M(43.0f), an.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - an.M(43.0f), an.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - an.M(13.0f), an.M(textView == null ? 42.0f : 48.0f));
            }
            krd krdVar = this.H;
            int u0 = textView == null ? ord.u0(ord.hj, krdVar) : ord.u0(ord.bj, krdVar);
            ord.f2.setColor(u0);
            ord.z2.setColor(u0);
            int alpha = ord.f2.getAlpha();
            ord.f2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, ord.f2);
            ord.f2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, ord.f2);
            ord.f2.setAlpha(alpha);
            if (!z) {
                String C = qo6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (ord.z2.measureText(C) / 2.0f), an.M(textView != null ? 37.0f : 31.0f), ord.z2);
                return;
            }
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (ord.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = ord.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(xr1.z(2, (int) rectF.centerX(), this.P), xr1.y(2, (int) rectF.centerY(), this.P), xr1.w(2, (int) rectF.centerX(), this.P), xr1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(an.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-an.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(kq6 kq6Var) {
        this.w = kq6Var;
        this.I = kq6Var.e;
        vg0 vg0Var = this.c;
        vg0Var.getImageReceiver().d = this.I;
        boolean D = dm3.D(kq6Var.a);
        int i = this.I;
        i5b i5bVar = this.d;
        if (D) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(kq6Var.a));
            if (b2 != null) {
                this.n.q(b2);
                i5bVar.l(b03.m(0, b2.first_name, b2.last_name), false);
                vg0Var.g(b2, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-kq6Var.a));
        if (O0 != null) {
            this.n.p(O0);
            i5bVar.l(O0.title, false);
            vg0Var.g(O0, this.n);
        }
    }

    @Override // hrd
    public final void updateColors() {
        int u0;
        try {
            if (this.a == null || (u0 = ord.u0(ord.cj, this.H)) == this.b) {
                return;
            }
            this.b = u0;
            ord.G1(this.a, u0, false);
            ord.G1(this.a, u0, true);
            this.a.invalidateSelf();
            vg0 vg0Var = this.c;
            if (vg0Var != null) {
                vg0Var.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
