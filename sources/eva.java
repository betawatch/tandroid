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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class eva extends FrameLayout implements h0c {
    public final k0c E;
    public int F;
    public final ke7 G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public tx9 a;
    public int b;
    public final mf0 c;
    public final xxa d;
    public int e;
    public final TextView f;
    public boolean h;
    public ad0 n;
    public final byte r;
    public final RectF s;
    public pk6 w;
    public xj6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public eva(int i, k0c k0cVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.F = znc.t0;
        this.G = new ke7(this, (byte) 29);
        this.L = "";
        this.E = k0cVar;
        this.r = i;
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        this.n = new ad0((k0c) null);
        xxa xxaVar = new xxa(context);
        this.d = xxaVar;
        xw7.i(xxaVar);
        xxaVar.setTextSize(16);
        r1c.W(xxaVar, p0c.A6, k0cVar);
        xxaVar.setTypeface(bm.o());
        xxaVar.setGravity(wi6.a0 ? 5 : 3);
        xxaVar.setScrollNonFitText(true);
        boolean z2 = wi6.a0;
        if (z) {
            addView(mf0Var, o6f.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = wi6.a0;
            addView(xxaVar, o6f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            r1c.X(textView, p0c.u6, k0cVar);
            textView.setGravity(wi6.a0 ? 5 : 3);
            boolean z4 = wi6.a0;
            addView(textView, o6f.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(mf0Var, o6f.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = wi6.a0;
            addView(xxaVar, o6f.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        eva evaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) > 1.0E-6d || Math.abs(this.J - d2) > 1.0E-6d || TextUtils.isEmpty(this.L)) {
            this.H = true;
            evaVar = this;
            Utilities.e.b(new dva(evaVar, d, d2, (byte) 0));
        } else {
            evaVar = this;
        }
        return evaVar.L;
    }

    public final void b(fc7 fc7Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        xxa xxaVar = this.d;
        mf0 mf0Var = this.c;
        k0c k0cVar = this.E;
        TextView textView = this.f;
        if (fc7Var != null && (message = fc7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            r1c.x(this, drawable, p0c.Wi, k0cVar, PorterDuff.Mode.MULTIPLY);
            int u0 = p0c.u0(p0c.cj, k0cVar);
            tx9 g0 = p0c.g0(bm.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            jp2 jp2Var = new jp2(g0, drawable);
            int M = bm.M(42.0f);
            int M2 = bm.M(42.0f);
            jp2Var.h = M;
            jp2Var.n = M2;
            int M3 = bm.M(24.0f);
            int M4 = bm.M(24.0f);
            jp2Var.e = M3;
            jp2Var.f = M4;
            mf0Var.setImageDrawable(jp2Var);
            xxaVar.l(o40.f(xxaVar, pk7.u1(this.F).C1(qi3.n(fc7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = fc7Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), bm.q.x - bm.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = fc7Var.d1();
        if (fc7.v3(fc7Var.k)) {
            d1 = fc7.F1(fc7Var.k.fwd_from.from_id);
        }
        this.F = fc7Var.K1;
        String str2 = !TextUtils.isEmpty(fc7Var.k.media.address) ? fc7Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(fc7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.F;
            if (d1 > 0) {
                TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(d1));
                if (Z1 != null) {
                    this.n = new ad0(0, Z1);
                    charSequence = moc.r(Z1);
                    mf0Var.g(Z1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = fc7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-d1));
                if (M0 != null) {
                    ad0 ad0Var = new ad0(M0);
                    this.n = ad0Var;
                    charSequence = M0.title;
                    mf0Var.g(M0, ad0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = fc7Var.k.media.geo;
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
                spannableString.setSpan(new fi6(xxaVar, bm.M(100.0f), 0, k0cVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(fc7Var.k.media.title)) {
                charSequence = fc7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            r1c.x(this, drawable2, p0c.Wi, k0cVar, PorterDuff.Mode.MULTIPLY);
            int u02 = p0c.u0(p0c.cj, k0cVar);
            tx9 g02 = p0c.g0(bm.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            jp2 jp2Var2 = new jp2(g02, drawable2);
            int M5 = bm.M(f);
            int M6 = bm.M(f);
            jp2Var2.h = M5;
            jp2Var2.n = M6;
            int M7 = bm.M(24.0f);
            int M8 = bm.M(24.0f);
            jp2Var2.e = M7;
            jp2Var2.f = M8;
            mf0Var.setImageDrawable(jp2Var2);
        }
        xxaVar.l(charSequence, false);
        double d = fc7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(fc7Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(wi6.M0(2131748448, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(wi6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + wi6.y(distanceTo, 0, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm.g3(this.G);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.G);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        pk6 pk6Var = this.w;
        if (pk6Var == null) {
            xj6 xj6Var = this.x;
            if (xj6Var == null) {
                return;
            }
            TLRPC.Message message = xj6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = pk6Var.c;
            i2 = pk6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.F).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = wi6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(bm.M(13.0f), bm.M(textView != null ? 18.0f : 12.0f), bm.M(43.0f), bm.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - bm.M(43.0f), bm.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - bm.M(13.0f), bm.M(textView == null ? 42.0f : 48.0f));
            }
            k0c k0cVar = this.E;
            int u0 = textView == null ? p0c.u0(p0c.hj, k0cVar) : p0c.u0(p0c.bj, k0cVar);
            p0c.f2.setColor(u0);
            p0c.z2.setColor(u0);
            int alpha = p0c.f2.getAlpha();
            p0c.f2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, p0c.f2);
            p0c.f2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, p0c.f2);
            p0c.f2.setAlpha(alpha);
            if (!z) {
                String C = wi6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (p0c.z2.measureText(C) / 2.0f), bm.M(textView != null ? 37.0f : 31.0f), p0c.z2);
                return;
            }
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (p0c.z2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = p0c.z2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(xr1.A(2, (int) rectF.centerX(), this.M), xr1.z(2, (int) rectF.centerY(), this.M), xr1.x(2, (int) rectF.centerX(), this.M), xr1.m(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-bm.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(pk6 pk6Var) {
        this.w = pk6Var;
        this.F = pk6Var.e;
        mf0 mf0Var = this.c;
        mf0Var.getImageReceiver().d = this.F;
        boolean D = qi3.D(pk6Var.a);
        int i = this.F;
        xxa xxaVar = this.d;
        if (D) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(pk6Var.a));
            if (Z1 != null) {
                this.n.q(Z1);
                xxaVar.l(yx2.m(0, Z1.first_name, Z1.last_name), false);
                mf0Var.g(Z1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-pk6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            xxaVar.l(M0.title, false);
            mf0Var.g(M0, this.n);
        }
    }

    @Override // h0c
    public final void updateColors() {
        int u0;
        try {
            if (this.a == null || (u0 = p0c.u0(p0c.cj, this.E)) == this.b) {
                return;
            }
            this.b = u0;
            p0c.F1(this.a, u0, false);
            p0c.F1(this.a, u0, true);
            this.a.invalidateSelf();
            mf0 mf0Var = this.c;
            if (mf0Var != null) {
                mf0Var.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
