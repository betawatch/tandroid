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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ppa extends FrameLayout implements otb {
    public final rtb E;
    public int F;
    public final opa G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public eg0 a;
    public int b;
    public final af0 c;
    public final tra d;
    public int e;
    public final TextView f;
    public boolean h;
    public oc0 n;
    public final byte r;
    public final RectF s;
    public hh6 w;
    public pg6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public ppa(int i, rtb rtbVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.F = xgc.t0;
        this.G = new opa(this, (byte) 0);
        this.L = "";
        this.E = rtbVar;
        this.r = i;
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(21.0f));
        this.n = new oc0((rtb) null);
        tra traVar = new tra(context);
        this.d = traVar;
        ds7.i(traVar);
        traVar.setTextSize(16);
        uub.W(traVar, wtb.G6, rtbVar);
        traVar.setTypeface(ol.o());
        traVar.setGravity(of6.a0 ? 5 : 3);
        traVar.setScrollNonFitText(true);
        boolean z2 = of6.a0;
        if (z) {
            addView(af0Var, sye.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = of6.a0;
            addView(traVar, sye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            uub.X(textView, wtb.A6, rtbVar);
            textView.setGravity(of6.a0 ? 5 : 3);
            boolean z4 = of6.a0;
            addView(textView, sye.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(af0Var, sye.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = of6.a0;
            addView(traVar, sye.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        ppa ppaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) > 1.0E-6d || Math.abs(this.J - d2) > 1.0E-6d || TextUtils.isEmpty(this.L)) {
            this.H = true;
            ppaVar = this;
            Utilities.e.c(new npa(ppaVar, d, d2, (byte) 0));
        } else {
            ppaVar = this;
        }
        return ppaVar.L;
    }

    public final void b(s87 s87Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        tra traVar = this.d;
        af0 af0Var = this.c;
        rtb rtbVar = this.E;
        TextView textView = this.f;
        if (s87Var != null && (message = s87Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            uub.x(this, drawable, wtb.ej, rtbVar, PorterDuff.Mode.MULTIPLY);
            int v0 = wtb.v0(wtb.kj, rtbVar);
            eg0 h0 = wtb.h0(ol.M(42.0f), v0, v0);
            this.a = h0;
            this.b = v0;
            po2 po2Var = new po2(h0, drawable);
            int M = ol.M(42.0f);
            int M2 = ol.M(42.0f);
            po2Var.h = M;
            po2Var.n = M2;
            int M3 = ol.M(24.0f);
            int M4 = ol.M(24.0f);
            po2Var.e = M3;
            po2Var.f = M4;
            af0Var.setImageDrawable(po2Var);
            traVar.l(z00.f(traVar, yg7.s1(this.F).A1(uh3.n(s87Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = s87Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), ol.q.x - ol.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long Z0 = s87Var.Z0();
        if (s87.l3(s87Var.k)) {
            Z0 = s87.B1(s87Var.k.fwd_from.from_id);
        }
        this.F = s87Var.K1;
        String str2 = !TextUtils.isEmpty(s87Var.k.media.address) ? s87Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(s87Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.F;
            if (Z0 > 0) {
                TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(Z0));
                if (X1 != null) {
                    this.n = new oc0(0, X1);
                    charSequence = lhc.r(X1);
                    af0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = s87Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-Z0));
                if (M0 != null) {
                    oc0 oc0Var = new oc0(M0);
                    this.n = oc0Var;
                    charSequence = M0.title;
                    af0Var.g(M0, oc0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = s87Var.k.media.geo;
                    charSequence = a(geoPoint2.lat, geoPoint2._long);
                    isEmpty = false;
                }
            }
        } else {
            f = 42.0f;
            charSequence = "";
        }
        if (TextUtils.isEmpty(charSequence)) {
            if (this.K == null) {
                SpannableString spannableString = new SpannableString("dkaraush has been here");
                this.K = spannableString;
                spannableString.setSpan(new xe6(traVar, ol.M(100.0f), 0, rtbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(s87Var.k.media.title)) {
                charSequence = s87Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            uub.x(this, drawable2, wtb.ej, rtbVar, PorterDuff.Mode.MULTIPLY);
            int v02 = wtb.v0(wtb.kj, rtbVar);
            eg0 h02 = wtb.h0(ol.M(f), v02, v02);
            this.a = h02;
            this.b = v02;
            po2 po2Var2 = new po2(h02, drawable2);
            int M5 = ol.M(f);
            int M6 = ol.M(f);
            po2Var2.h = M5;
            po2Var2.n = M6;
            int M7 = ol.M(24.0f);
            int M8 = ol.M(24.0f);
            po2Var2.e = M7;
            po2Var2.f = M8;
            af0Var.setImageDrawable(po2Var2);
        }
        traVar.l(charSequence, false);
        double d = s87Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(s87Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(of6.M0(2131748522, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(of6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + of6.y(distanceTo, 0, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ol.d3(this.G);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ol.r(this.G);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        hh6 hh6Var = this.w;
        if (hh6Var == null) {
            pg6 pg6Var = this.x;
            if (pg6Var == null) {
                return;
            }
            TLRPC.Message message = pg6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = hh6Var.c;
            i2 = hh6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.F).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = of6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(ol.M(13.0f), ol.M(textView != null ? 18.0f : 12.0f), ol.M(43.0f), ol.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - ol.M(43.0f), ol.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - ol.M(13.0f), ol.M(textView == null ? 42.0f : 48.0f));
            }
            rtb rtbVar = this.E;
            int v0 = textView == null ? wtb.v0(wtb.pj, rtbVar) : wtb.v0(wtb.jj, rtbVar);
            wtb.l2.setColor(v0);
            wtb.F2.setColor(v0);
            int alpha = wtb.l2.getAlpha();
            wtb.l2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, wtb.l2);
            wtb.l2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, wtb.l2);
            wtb.l2.setAlpha(alpha);
            if (!z) {
                String C = of6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (wtb.F2.measureText(C) / 2.0f), ol.M(textView != null ? 37.0f : 31.0f), wtb.F2);
                return;
            }
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (wtb.F2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = wtb.F2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(cq1.A(2, (int) rectF.centerX(), this.M), cq1.y(2, (int) rectF.centerY(), this.M), cq1.w(2, (int) rectF.centerX(), this.M), cq1.i(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ol.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-ol.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(hh6 hh6Var) {
        this.w = hh6Var;
        this.F = hh6Var.e;
        af0 af0Var = this.c;
        af0Var.getImageReceiver().d = this.F;
        boolean D = uh3.D(hh6Var.a);
        int i = this.F;
        tra traVar = this.d;
        if (D) {
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(hh6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                traVar.l(ix2.m(0, X1.first_name, X1.last_name), false);
                af0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-hh6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            traVar.l(M0.title, false);
            af0Var.g(M0, this.n);
        }
    }

    @Override // otb
    public final void updateColors() {
        int v0;
        try {
            if (this.a == null || (v0 = wtb.v0(wtb.kj, this.E)) == this.b) {
                return;
            }
            this.b = v0;
            wtb.F1(this.a, v0, false);
            wtb.F1(this.a, v0, true);
            this.a.invalidateSelf();
            af0 af0Var = this.c;
            if (af0Var != null) {
                af0Var.invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
