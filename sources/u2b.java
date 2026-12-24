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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u2b extends FrameLayout implements e8c {
    public final h8c H;
    public int I;
    public final kk7 J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public l4a a;
    public int b;
    public final yg0 c;
    public final p5b d;
    public int e;
    public final TextView f;
    public boolean h;
    public le0 n;
    public final byte r;
    public final RectF s;
    public rq6 w;
    public zp6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public u2b(int i, h8c h8cVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.I = hwc.w0;
        this.J = new kk7(this, (byte) 29);
        this.O = "";
        this.H = h8cVar;
        this.r = i;
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(21.0f));
        this.n = new le0((h8c) null);
        p5b p5bVar = new p5b(context);
        this.d = p5bVar;
        j38.i(p5bVar);
        p5bVar.setTextSize(16);
        n9c.W(p5bVar, l8c.A6, h8cVar);
        p5bVar.setTypeface(cn.o());
        p5bVar.setGravity(xo6.a0 ? 5 : 3);
        p5bVar.setScrollNonFitText(true);
        boolean z2 = xo6.a0;
        if (z) {
            addView(yg0Var, mgf.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = xo6.a0;
            addView(p5bVar, mgf.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            n9c.X(textView, l8c.u6, h8cVar);
            textView.setGravity(xo6.a0 ? 5 : 3);
            boolean z4 = xo6.a0;
            addView(textView, mgf.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(yg0Var, mgf.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = xo6.a0;
            addView(p5bVar, mgf.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        u2b u2bVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) > 1.0E-6d || Math.abs(this.M - d2) > 1.0E-6d || TextUtils.isEmpty(this.O)) {
            this.K = true;
            u2bVar = this;
            Utilities.e.b(new t2b(u2bVar, d, d2, (byte) 0));
        } else {
            u2bVar = this;
        }
        return u2bVar.O;
    }

    public final void b(fi7 fi7Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        p5b p5bVar = this.d;
        yg0 yg0Var = this.c;
        h8c h8cVar = this.H;
        TextView textView = this.f;
        if (fi7Var != null && (message = fi7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            n9c.x(this, drawable, l8c.Wi, h8cVar, PorterDuff.Mode.MULTIPLY);
            int u0 = l8c.u0(l8c.cj, h8cVar);
            l4a g0 = l8c.g0(cn.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            sr2 sr2Var = new sr2(g0, drawable);
            int M = cn.M(42.0f);
            int M2 = cn.M(42.0f);
            sr2Var.h = M;
            sr2Var.n = M2;
            int M3 = cn.M(24.0f);
            int M4 = cn.M(24.0f);
            sr2Var.e = M3;
            sr2Var.f = M4;
            yg0Var.setImageDrawable(sr2Var);
            p5bVar.l(y50.f(p5bVar, pq7.v1(this.I).D1(km3.n(fi7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = fi7Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), cn.q.x - cn.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = fi7Var.d1();
        if (fi7.x3(fi7Var.k)) {
            d1 = fi7.F1(fi7Var.k.fwd_from.from_id);
        }
        this.I = fi7Var.K1;
        String str2 = !TextUtils.isEmpty(fi7Var.k.media.address) ? fi7Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(fi7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.I;
            if (d1 > 0) {
                TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(d1));
                if (a2 != null) {
                    this.n = new le0(0, a2);
                    charSequence = uwc.r(a2);
                    yg0Var.g(a2, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = fi7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-d1));
                if (N0 != null) {
                    le0 le0Var = new le0(N0);
                    this.n = le0Var;
                    charSequence = N0.title;
                    yg0Var.g(N0, le0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = fi7Var.k.media.geo;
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
                spannableString.setSpan(new go6(p5bVar, cn.M(100.0f), 0, h8cVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(fi7Var.k.media.title)) {
                charSequence = fi7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            n9c.x(this, drawable2, l8c.Wi, h8cVar, PorterDuff.Mode.MULTIPLY);
            int u02 = l8c.u0(l8c.cj, h8cVar);
            l4a g02 = l8c.g0(cn.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            sr2 sr2Var2 = new sr2(g02, drawable2);
            int M5 = cn.M(f);
            int M6 = cn.M(f);
            sr2Var2.h = M5;
            sr2Var2.n = M6;
            int M7 = cn.M(24.0f);
            int M8 = cn.M(24.0f);
            sr2Var2.e = M7;
            sr2Var2.f = M8;
            yg0Var.setImageDrawable(sr2Var2);
        }
        p5bVar.l(charSequence, false);
        double d = fi7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(fi7Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(xo6.M0(2131748415, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(xo6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + xo6.y(distanceTo, 0, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn.g3(this.J);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn.r(this.J);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        rq6 rq6Var = this.w;
        if (rq6Var == null) {
            zp6 zp6Var = this.x;
            if (zp6Var == null) {
                return;
            }
            TLRPC.Message message = zp6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = rq6Var.c;
            i2 = rq6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.I).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = xo6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(cn.M(13.0f), cn.M(textView != null ? 18.0f : 12.0f), cn.M(43.0f), cn.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - cn.M(43.0f), cn.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - cn.M(13.0f), cn.M(textView == null ? 42.0f : 48.0f));
            }
            h8c h8cVar = this.H;
            int u0 = textView == null ? l8c.u0(l8c.hj, h8cVar) : l8c.u0(l8c.bj, h8cVar);
            l8c.f2.setColor(u0);
            l8c.z2.setColor(u0);
            int alpha = l8c.f2.getAlpha();
            l8c.f2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, l8c.f2);
            l8c.f2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, l8c.f2);
            l8c.f2.setAlpha(alpha);
            if (!z) {
                String C = xo6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (l8c.z2.measureText(C) / 2.0f), cn.M(textView != null ? 37.0f : 31.0f), l8c.z2);
                return;
            }
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (l8c.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = l8c.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(ds1.z(2, (int) rectF.centerX(), this.P), ds1.y(2, (int) rectF.centerY(), this.P), ds1.w(2, (int) rectF.centerX(), this.P), ds1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cn.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-cn.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(rq6 rq6Var) {
        this.w = rq6Var;
        this.I = rq6Var.e;
        yg0 yg0Var = this.c;
        yg0Var.getImageReceiver().d = this.I;
        boolean D = km3.D(rq6Var.a);
        int i = this.I;
        p5b p5bVar = this.d;
        if (D) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(rq6Var.a));
            if (a2 != null) {
                this.n.q(a2);
                p5bVar.l(j03.m(0, a2.first_name, a2.last_name), false);
                yg0Var.g(a2, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-rq6Var.a));
        if (N0 != null) {
            this.n.p(N0);
            p5bVar.l(N0.title, false);
            yg0Var.g(N0, this.n);
        }
    }

    @Override // e8c
    public final void updateColors() {
        int u0;
        try {
            if (this.a == null || (u0 = l8c.u0(l8c.cj, this.H)) == this.b) {
                return;
            }
            this.b = u0;
            l8c.G1(this.a, u0, false);
            l8c.G1(this.a, u0, true);
            this.a.invalidateSelf();
            yg0 yg0Var = this.c;
            if (yg0Var != null) {
                yg0Var.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
