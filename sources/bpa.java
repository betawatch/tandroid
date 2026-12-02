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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class bpa extends FrameLayout implements xsb {
    public final atb E;
    public int F;
    public final apa G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public rf0 a;
    public int b;
    public final ne0 c;
    public final era d;
    public int e;
    public final TextView f;
    public boolean h;
    public bc0 n;
    public final byte r;
    public final RectF s;
    public ng6 w;
    public vf6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public bpa(int i, atb atbVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.F = dgc.t0;
        this.G = new apa(this, (byte) 0);
        this.L = "";
        this.E = atbVar;
        this.r = i;
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(21.0f));
        this.n = new bc0((atb) null);
        era eraVar = new era(context);
        this.d = eraVar;
        or7.i(eraVar);
        eraVar.setTextSize(16);
        cub.W(eraVar, etb.G6, atbVar);
        eraVar.setTypeface(gl.o());
        eraVar.setGravity(ue6.a0 ? 5 : 3);
        eraVar.setScrollNonFitText(true);
        boolean z2 = ue6.a0;
        if (z) {
            addView(ne0Var, vxe.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = ue6.a0;
            addView(eraVar, vxe.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            cub.X(textView, etb.A6, atbVar);
            textView.setGravity(ue6.a0 ? 5 : 3);
            boolean z4 = ue6.a0;
            addView(textView, vxe.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(ne0Var, vxe.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = ue6.a0;
            addView(eraVar, vxe.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        bpa bpaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) > 1.0E-6d || Math.abs(this.J - d2) > 1.0E-6d || TextUtils.isEmpty(this.L)) {
            this.H = true;
            bpaVar = this;
            Utilities.e.c(new zoa(bpaVar, d, d2, (byte) 0));
        } else {
            bpaVar = this;
        }
        return bpaVar.L;
    }

    public final void b(z77 z77Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        era eraVar = this.d;
        ne0 ne0Var = this.c;
        atb atbVar = this.E;
        TextView textView = this.f;
        if (z77Var != null && (message = z77Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            cub.x(this, drawable, etb.ej, atbVar, PorterDuff.Mode.MULTIPLY);
            int v0 = etb.v0(etb.kj, atbVar);
            rf0 h0 = etb.h0(gl.M(42.0f), v0, v0);
            this.a = h0;
            this.b = v0;
            co2 co2Var = new co2(h0, drawable);
            int M = gl.M(42.0f);
            int M2 = gl.M(42.0f);
            co2Var.h = M;
            co2Var.n = M2;
            int M3 = gl.M(24.0f);
            int M4 = gl.M(24.0f);
            co2Var.e = M3;
            co2Var.f = M4;
            ne0Var.setImageDrawable(co2Var);
            eraVar.l(m00.f(eraVar, fg7.s1(this.F).A1(bh3.n(z77Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = z77Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), gl.q.x - gl.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long Z0 = z77Var.Z0();
        if (z77.l3(z77Var.k)) {
            Z0 = z77.B1(z77Var.k.fwd_from.from_id);
        }
        this.F = z77Var.K1;
        String str2 = !TextUtils.isEmpty(z77Var.k.media.address) ? z77Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(z77Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.F;
            if (Z0 > 0) {
                TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(Z0));
                if (X1 != null) {
                    this.n = new bc0(0, X1);
                    charSequence = rgc.r(X1);
                    ne0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = z77Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-Z0));
                if (M0 != null) {
                    bc0 bc0Var = new bc0(M0);
                    this.n = bc0Var;
                    charSequence = M0.title;
                    ne0Var.g(M0, bc0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = z77Var.k.media.geo;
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
                spannableString.setSpan(new de6(eraVar, gl.M(100.0f), 0, atbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(z77Var.k.media.title)) {
                charSequence = z77Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            cub.x(this, drawable2, etb.ej, atbVar, PorterDuff.Mode.MULTIPLY);
            int v02 = etb.v0(etb.kj, atbVar);
            rf0 h02 = etb.h0(gl.M(f), v02, v02);
            this.a = h02;
            this.b = v02;
            co2 co2Var2 = new co2(h02, drawable2);
            int M5 = gl.M(f);
            int M6 = gl.M(f);
            co2Var2.h = M5;
            co2Var2.n = M6;
            int M7 = gl.M(24.0f);
            int M8 = gl.M(24.0f);
            co2Var2.e = M7;
            co2Var2.f = M8;
            ne0Var.setImageDrawable(co2Var2);
        }
        eraVar.l(charSequence, false);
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
                textView.setText(ue6.M0(2131748522, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(ue6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + ue6.y(distanceTo, 0, null));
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
        ng6 ng6Var = this.w;
        if (ng6Var == null) {
            vf6 vf6Var = this.x;
            if (vf6Var == null) {
                return;
            }
            TLRPC.Message message = vf6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = ng6Var.c;
            i2 = ng6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.F).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = ue6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(gl.M(13.0f), gl.M(textView != null ? 18.0f : 12.0f), gl.M(43.0f), gl.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - gl.M(43.0f), gl.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - gl.M(13.0f), gl.M(textView == null ? 42.0f : 48.0f));
            }
            atb atbVar = this.E;
            int v0 = textView == null ? etb.v0(etb.pj, atbVar) : etb.v0(etb.jj, atbVar);
            etb.l2.setColor(v0);
            etb.F2.setColor(v0);
            int alpha = etb.l2.getAlpha();
            etb.l2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, etb.l2);
            etb.l2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, etb.l2);
            etb.l2.setAlpha(alpha);
            if (!z) {
                String C = ue6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (etb.F2.measureText(C) / 2.0f), gl.M(textView != null ? 37.0f : 31.0f), etb.F2);
                return;
            }
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (etb.F2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = etb.F2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(pp1.A(2, (int) rectF.centerX(), this.M), pp1.y(2, (int) rectF.centerY(), this.M), pp1.w(2, (int) rectF.centerX(), this.M), pp1.i(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-gl.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(ng6 ng6Var) {
        this.w = ng6Var;
        this.F = ng6Var.e;
        ne0 ne0Var = this.c;
        ne0Var.getImageReceiver().d = this.F;
        boolean D = bh3.D(ng6Var.a);
        int i = this.F;
        era eraVar = this.d;
        if (D) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(ng6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                eraVar.l(pw2.m(0, X1.first_name, X1.last_name), false);
                ne0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-ng6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            eraVar.l(M0.title, false);
            ne0Var.g(M0, this.n);
        }
    }

    @Override // xsb
    public final void updateColors() {
        int v0;
        try {
            if (this.a == null || (v0 = etb.v0(etb.kj, this.E)) == this.b) {
                return;
            }
            this.b = v0;
            etb.F1(this.a, v0, false);
            etb.F1(this.a, v0, true);
            this.a.invalidateSelf();
            ne0 ne0Var = this.c;
            if (ne0Var != null) {
                ne0Var.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
