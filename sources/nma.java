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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nma extends FrameLayout implements tue {
    public final wue H;
    public int I;
    public final o6a J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public rq9 a;
    public int b;
    public final wf0 c;
    public final kpa d;
    public int e;
    public final TextView f;
    public boolean h;
    public nd0 n;
    public final byte r;
    public final RectF s;
    public hh6 w;
    public qg6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public nma(int i, wue wueVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.I = zhf.w0;
        this.J = new o6a(this, (byte) 3);
        this.O = "";
        this.H = wueVar;
        this.r = i;
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(21.0f));
        this.n = new nd0((wue) null);
        kpa kpaVar = new kpa(context);
        this.d = kpaVar;
        ws7.i(kpaVar);
        kpaVar.setTextSize(16);
        bwe.W(kpaVar, ave.A6, wueVar);
        kpaVar.setTypeface(pm.o());
        kpaVar.setGravity(rf6.a0 ? 5 : 3);
        kpaVar.setScrollNonFitText(true);
        boolean z2 = rf6.a0;
        if (z) {
            addView(wf0Var, g2i.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = rf6.a0;
            addView(kpaVar, g2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            bwe.X(textView, ave.u6, wueVar);
            textView.setGravity(rf6.a0 ? 5 : 3);
            boolean z4 = rf6.a0;
            addView(textView, g2i.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(wf0Var, g2i.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = rf6.a0;
            addView(kpaVar, g2i.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        nma nmaVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) > 1.0E-6d || Math.abs(this.M - d2) > 1.0E-6d || TextUtils.isEmpty(this.O)) {
            this.K = true;
            nmaVar = this;
            Utilities.e.b(new mma(nmaVar, d, d2, (byte) 0));
        } else {
            nmaVar = this;
        }
        return nmaVar.O;
    }

    public final void b(z77 z77Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        fac facVar;
        kpa kpaVar = this.d;
        wf0 wf0Var = this.c;
        wue wueVar = this.H;
        TextView textView = this.f;
        if (z77Var != null && (facVar = z77Var.k) != null && facVar.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            bwe.x(this, drawable, ave.Wi, wueVar, PorterDuff.Mode.MULTIPLY);
            int u0 = ave.u0(ave.cj, wueVar);
            rq9 g0 = ave.g0(pm.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            in2 in2Var = new in2(g0, drawable);
            int M = pm.M(42.0f);
            int M2 = pm.M(42.0f);
            in2Var.h = M;
            in2Var.n = M2;
            int M3 = pm.M(24.0f);
            int M4 = pm.M(24.0f);
            in2Var.e = M3;
            in2Var.f = M4;
            wf0Var.setImageDrawable(in2Var);
            kpaVar.l(c50.f(kpaVar, gg7.w1(this.I).E1(nth.n(z77Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = z77Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), pm.q.x - pm.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = z77Var.d1();
        if (z77.z3(z77Var.k)) {
            d1 = z77.G1(z77Var.k.fwd_from.from_id);
        }
        this.I = z77Var.K1;
        String str2 = !TextUtils.isEmpty(z77Var.k.media.address) ? z77Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(z77Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.I;
            if (d1 > 0) {
                s8d b2 = gg7.w1(i).b2(Long.valueOf(d1));
                if (b2 != null) {
                    this.n = new nd0(0, b2);
                    charSequence = iif.r(b2);
                    wf0Var.g(b2, this.n);
                } else {
                    lyb lybVar = z77Var.k.media.geo;
                    charSequence = a(lybVar.lat, lybVar._long);
                    isEmpty = false;
                }
            } else {
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-d1));
                if (O0 != null) {
                    nd0 nd0Var = new nd0(O0);
                    this.n = nd0Var;
                    charSequence = O0.title;
                    wf0Var.g(O0, nd0Var);
                } else {
                    lyb lybVar2 = z77Var.k.media.geo;
                    charSequence = a(lybVar2.lat, lybVar2._long);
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
                spannableString.setSpan(new je6(kpaVar, pm.M(100.0f), 0, wueVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(z77Var.k.media.title)) {
                charSequence = z77Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            bwe.x(this, drawable2, ave.Wi, wueVar, PorterDuff.Mode.MULTIPLY);
            int u02 = ave.u0(ave.cj, wueVar);
            rq9 g02 = ave.g0(pm.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            in2 in2Var2 = new in2(g02, drawable2);
            int M5 = pm.M(f);
            int M6 = pm.M(f);
            in2Var2.h = M5;
            in2Var2.n = M6;
            int M7 = pm.M(24.0f);
            int M8 = pm.M(24.0f);
            in2Var2.e = M7;
            in2Var2.f = M8;
            wf0Var.setImageDrawable(in2Var2);
        }
        kpaVar.l(charSequence, false);
        double d = z77Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(z77Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(rf6.M0(2131748415, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(rf6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + rf6.y(distanceTo, 0, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pm.h3(this.J);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm.r(this.J);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        hh6 hh6Var = this.w;
        if (hh6Var == null) {
            qg6 qg6Var = this.x;
            if (qg6Var == null) {
                return;
            }
            fac facVar = qg6Var.b;
            int i3 = facVar.date;
            i2 = facVar.media.period;
            i = i3 + i2;
        } else {
            i = hh6Var.c;
            i2 = hh6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.I).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = rf6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(pm.M(13.0f), pm.M(textView != null ? 18.0f : 12.0f), pm.M(43.0f), pm.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - pm.M(43.0f), pm.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - pm.M(13.0f), pm.M(textView == null ? 42.0f : 48.0f));
            }
            wue wueVar = this.H;
            int u0 = textView == null ? ave.u0(ave.hj, wueVar) : ave.u0(ave.bj, wueVar);
            ave.f2.setColor(u0);
            ave.z2.setColor(u0);
            int alpha = ave.f2.getAlpha();
            ave.f2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, ave.f2);
            ave.f2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, ave.f2);
            ave.f2.setAlpha(alpha);
            if (!z) {
                String C = rf6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (ave.z2.measureText(C) / 2.0f), pm.M(textView != null ? 37.0f : 31.0f), ave.z2);
                return;
            }
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (ave.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = ave.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(vp1.z(2, (int) rectF.centerX(), this.P), vp1.y(2, (int) rectF.centerY(), this.P), vp1.w(2, (int) rectF.centerX(), this.P), vp1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pm.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-pm.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(hh6 hh6Var) {
        this.w = hh6Var;
        this.I = hh6Var.e;
        wf0 wf0Var = this.c;
        wf0Var.getImageReceiver().d = this.I;
        boolean D = nth.D(hh6Var.a);
        int i = this.I;
        kpa kpaVar = this.d;
        if (D) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(hh6Var.a));
            if (b2 != null) {
                this.n.p(b2);
                kpaVar.l(uv2.m(0, b2.first_name, b2.last_name), false);
                wf0Var.g(b2, this.n);
                return;
            }
            return;
        }
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-hh6Var.a));
        if (O0 != null) {
            this.n.o(O0);
            kpaVar.l(O0.title, false);
            wf0Var.g(O0, this.n);
        }
    }

    @Override // tue
    public final void updateColors() {
        int u0;
        try {
            if (this.a == null || (u0 = ave.u0(ave.cj, this.H)) == this.b) {
                return;
            }
            this.b = u0;
            ave.G1(this.a, u0, false);
            ave.G1(this.a, u0, true);
            this.a.invalidateSelf();
            wf0 wf0Var = this.c;
            if (wf0Var != null) {
                wf0Var.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
