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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mma extends FrameLayout implements hqb {
    public final kqb E;
    public int F;
    public final uj7 G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public hf0 a;
    public int b;
    public final de0 c;
    public final qoa d;
    public int e;
    public final TextView f;
    public boolean h;
    public rb0 n;
    public final byte r;
    public final RectF s;
    public le6 w;
    public td6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public mma(int i, kqb kqbVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.F = pdc.t0;
        this.G = new uj7(this, (byte) 28);
        this.L = "";
        this.E = kqbVar;
        this.r = i;
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(gl.M(21.0f));
        this.n = new rb0((kqb) null);
        qoa qoaVar = new qoa(context);
        this.d = qoaVar;
        ep7.i(qoaVar);
        qoaVar.setTextSize(16);
        nrb.W(qoaVar, pqb.G6, kqbVar);
        qoaVar.setTypeface(gl.o());
        qoaVar.setGravity(sc6.a0 ? 5 : 3);
        qoaVar.setScrollNonFitText(true);
        boolean z2 = sc6.a0;
        if (z) {
            addView(de0Var, que.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = sc6.a0;
            addView(qoaVar, que.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            nrb.X(textView, pqb.A6, kqbVar);
            textView.setGravity(sc6.a0 ? 5 : 3);
            boolean z4 = sc6.a0;
            addView(textView, que.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(de0Var, que.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = sc6.a0;
            addView(qoaVar, que.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        mma mmaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) > 1.0E-6d || Math.abs(this.J - d2) > 1.0E-6d || TextUtils.isEmpty(this.L)) {
            this.H = true;
            mmaVar = this;
            Utilities.e.c(new lma(mmaVar, d, d2, (byte) 0));
        } else {
            mmaVar = this;
        }
        return mmaVar.L;
    }

    public final void b(y57 y57Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        qoa qoaVar = this.d;
        de0 de0Var = this.c;
        kqb kqbVar = this.E;
        TextView textView = this.f;
        if (y57Var != null && (message = y57Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            nrb.x(this, drawable, pqb.ej, kqbVar, PorterDuff.Mode.MULTIPLY);
            int v0 = pqb.v0(pqb.kj, kqbVar);
            hf0 h0 = pqb.h0(gl.M(42.0f), v0, v0);
            this.a = h0;
            this.b = v0;
            in2 in2Var = new in2(h0, drawable);
            int M = gl.M(42.0f);
            int M2 = gl.M(42.0f);
            in2Var.h = M;
            in2Var.n = M2;
            int M3 = gl.M(24.0f);
            int M4 = gl.M(24.0f);
            in2Var.e = M3;
            in2Var.f = M4;
            de0Var.setImageDrawable(in2Var);
            qoaVar.l(b00.f(qoaVar, ce7.s1(this.F).A1(fg3.n(y57Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = y57Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), gl.q.x - gl.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long Z0 = y57Var.Z0();
        if (y57.l3(y57Var.k)) {
            Z0 = y57.B1(y57Var.k.fwd_from.from_id);
        }
        this.F = y57Var.K1;
        String str2 = !TextUtils.isEmpty(y57Var.k.media.address) ? y57Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(y57Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.F;
            if (Z0 > 0) {
                TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(Z0));
                if (X1 != null) {
                    this.n = new rb0(0, X1);
                    charSequence = cec.r(X1);
                    de0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = y57Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-Z0));
                if (M0 != null) {
                    rb0 rb0Var = new rb0(M0);
                    this.n = rb0Var;
                    charSequence = M0.title;
                    de0Var.g(M0, rb0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = y57Var.k.media.geo;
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
                spannableString.setSpan(new cc6(qoaVar, gl.M(100.0f), 0, kqbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(y57Var.k.media.title)) {
                charSequence = y57Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            nrb.x(this, drawable2, pqb.ej, kqbVar, PorterDuff.Mode.MULTIPLY);
            int v02 = pqb.v0(pqb.kj, kqbVar);
            hf0 h02 = pqb.h0(gl.M(f), v02, v02);
            this.a = h02;
            this.b = v02;
            in2 in2Var2 = new in2(h02, drawable2);
            int M5 = gl.M(f);
            int M6 = gl.M(f);
            in2Var2.h = M5;
            in2Var2.n = M6;
            int M7 = gl.M(24.0f);
            int M8 = gl.M(24.0f);
            in2Var2.e = M7;
            in2Var2.f = M8;
            de0Var.setImageDrawable(in2Var2);
        }
        qoaVar.l(charSequence, false);
        double d = y57Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(y57Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(sc6.M0(2131748525, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(sc6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + sc6.y(distanceTo, 0, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gl.d3(this.G);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.G);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        le6 le6Var = this.w;
        if (le6Var == null) {
            td6 td6Var = this.x;
            if (td6Var == null) {
                return;
            }
            TLRPC.Message message = td6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = le6Var.c;
            i2 = le6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.F).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = sc6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(gl.M(13.0f), gl.M(textView != null ? 18.0f : 12.0f), gl.M(43.0f), gl.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - gl.M(43.0f), gl.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - gl.M(13.0f), gl.M(textView == null ? 42.0f : 48.0f));
            }
            kqb kqbVar = this.E;
            int v0 = textView == null ? pqb.v0(pqb.pj, kqbVar) : pqb.v0(pqb.jj, kqbVar);
            pqb.l2.setColor(v0);
            pqb.F2.setColor(v0);
            int alpha = pqb.l2.getAlpha();
            pqb.l2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, pqb.l2);
            pqb.l2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, pqb.l2);
            pqb.l2.setAlpha(alpha);
            if (!z) {
                String C = sc6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (pqb.F2.measureText(C) / 2.0f), gl.M(textView != null ? 37.0f : 31.0f), pqb.F2);
                return;
            }
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (pqb.F2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = pqb.F2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(dp1.A(2, (int) rectF.centerX(), this.M), dp1.y(2, (int) rectF.centerY(), this.M), dp1.w(2, (int) rectF.centerX(), this.M), dp1.i(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-gl.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(le6 le6Var) {
        this.w = le6Var;
        this.F = le6Var.e;
        de0 de0Var = this.c;
        de0Var.getImageReceiver().d = this.F;
        boolean D = fg3.D(le6Var.a);
        int i = this.F;
        qoa qoaVar = this.d;
        if (D) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(le6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                qoaVar.l(uv2.m(0, X1.first_name, X1.last_name), false);
                de0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-le6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            qoaVar.l(M0.title, false);
            de0Var.g(M0, this.n);
        }
    }

    @Override // hqb
    public final void updateColors() {
        int v0;
        try {
            if (this.a == null || (v0 = pqb.v0(pqb.kj, this.E)) == this.b) {
                return;
            }
            this.b = v0;
            pqb.F1(this.a, v0, false);
            pqb.F1(this.a, v0, true);
            this.a.invalidateSelf();
            de0 de0Var = this.c;
            if (de0Var != null) {
                de0Var.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
