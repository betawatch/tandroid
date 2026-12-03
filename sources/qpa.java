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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qpa extends FrameLayout implements ptb {
    public final stb E;
    public int F;
    public final ppa G;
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
    public final ura d;
    public int e;
    public final TextView f;
    public boolean h;
    public oc0 n;
    public final byte r;
    public final RectF s;
    public ih6 w;
    public qg6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public qpa(int i, stb stbVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.F = ygc.t0;
        this.G = new ppa(this, (byte) 0);
        this.L = "";
        this.E = stbVar;
        this.r = i;
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(21.0f));
        this.n = new oc0((stb) null);
        ura uraVar = new ura(context);
        this.d = uraVar;
        es7.i(uraVar);
        uraVar.setTextSize(16);
        vub.W(uraVar, xtb.G6, stbVar);
        uraVar.setTypeface(ol.o());
        uraVar.setGravity(pf6.a0 ? 5 : 3);
        uraVar.setScrollNonFitText(true);
        boolean z2 = pf6.a0;
        if (z) {
            addView(af0Var, tye.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = pf6.a0;
            addView(uraVar, tye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            vub.X(textView, xtb.A6, stbVar);
            textView.setGravity(pf6.a0 ? 5 : 3);
            boolean z4 = pf6.a0;
            addView(textView, tye.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(af0Var, tye.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = pf6.a0;
            addView(uraVar, tye.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        qpa qpaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) > 1.0E-6d || Math.abs(this.J - d2) > 1.0E-6d || TextUtils.isEmpty(this.L)) {
            this.H = true;
            qpaVar = this;
            Utilities.e.c(new opa(qpaVar, d, d2, (byte) 0));
        } else {
            qpaVar = this;
        }
        return qpaVar.L;
    }

    public final void b(t87 t87Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        ura uraVar = this.d;
        af0 af0Var = this.c;
        stb stbVar = this.E;
        TextView textView = this.f;
        if (t87Var != null && (message = t87Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            vub.x(this, drawable, xtb.ej, stbVar, PorterDuff.Mode.MULTIPLY);
            int v0 = xtb.v0(xtb.kj, stbVar);
            eg0 h0 = xtb.h0(ol.M(42.0f), v0, v0);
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
            uraVar.l(z00.f(uraVar, zg7.s1(this.F).A1(uh3.n(t87Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = t87Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), ol.q.x - ol.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long Z0 = t87Var.Z0();
        if (t87.l3(t87Var.k)) {
            Z0 = t87.B1(t87Var.k.fwd_from.from_id);
        }
        this.F = t87Var.K1;
        String str2 = !TextUtils.isEmpty(t87Var.k.media.address) ? t87Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(t87Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.F;
            if (Z0 > 0) {
                TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(Z0));
                if (X1 != null) {
                    this.n = new oc0(0, X1);
                    charSequence = mhc.r(X1);
                    af0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = t87Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-Z0));
                if (M0 != null) {
                    oc0 oc0Var = new oc0(M0);
                    this.n = oc0Var;
                    charSequence = M0.title;
                    af0Var.g(M0, oc0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = t87Var.k.media.geo;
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
                spannableString.setSpan(new ye6(uraVar, ol.M(100.0f), 0, stbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(t87Var.k.media.title)) {
                charSequence = t87Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            vub.x(this, drawable2, xtb.ej, stbVar, PorterDuff.Mode.MULTIPLY);
            int v02 = xtb.v0(xtb.kj, stbVar);
            eg0 h02 = xtb.h0(ol.M(f), v02, v02);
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
        uraVar.l(charSequence, false);
        double d = t87Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(t87Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(pf6.M0(2131748522, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(pf6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + pf6.y(distanceTo, 0, null));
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
        ih6 ih6Var = this.w;
        if (ih6Var == null) {
            qg6 qg6Var = this.x;
            if (qg6Var == null) {
                return;
            }
            TLRPC.Message message = qg6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = ih6Var.c;
            i2 = ih6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.F).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = pf6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(ol.M(13.0f), ol.M(textView != null ? 18.0f : 12.0f), ol.M(43.0f), ol.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - ol.M(43.0f), ol.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - ol.M(13.0f), ol.M(textView == null ? 42.0f : 48.0f));
            }
            stb stbVar = this.E;
            int v0 = textView == null ? xtb.v0(xtb.pj, stbVar) : xtb.v0(xtb.jj, stbVar);
            xtb.l2.setColor(v0);
            xtb.F2.setColor(v0);
            int alpha = xtb.l2.getAlpha();
            xtb.l2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, xtb.l2);
            xtb.l2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, xtb.l2);
            xtb.l2.setAlpha(alpha);
            if (!z) {
                String C = pf6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (xtb.F2.measureText(C) / 2.0f), ol.M(textView != null ? 37.0f : 31.0f), xtb.F2);
                return;
            }
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (xtb.F2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = xtb.F2.getColor();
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

    public void setDialog(ih6 ih6Var) {
        this.w = ih6Var;
        this.F = ih6Var.e;
        af0 af0Var = this.c;
        af0Var.getImageReceiver().d = this.F;
        boolean D = uh3.D(ih6Var.a);
        int i = this.F;
        ura uraVar = this.d;
        if (D) {
            TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(ih6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                uraVar.l(ix2.m(0, X1.first_name, X1.last_name), false);
                af0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-ih6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            uraVar.l(M0.title, false);
            af0Var.g(M0, this.n);
        }
    }

    @Override // ptb
    public final void updateColors() {
        int v0;
        try {
            if (this.a == null || (v0 = xtb.v0(xtb.kj, this.E)) == this.b) {
                return;
            }
            this.b = v0;
            xtb.F1(this.a, v0, false);
            xtb.F1(this.a, v0, true);
            this.a.invalidateSelf();
            af0 af0Var = this.c;
            if (af0Var != null) {
                af0Var.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
