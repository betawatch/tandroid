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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hta extends FrameLayout implements rle {
    public final ule H;
    public int I;
    public final oca J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public qw9 a;
    public int b;
    public final cg0 c;
    public final bwa d;
    public int e;
    public final TextView f;
    public boolean h;
    public sd0 n;
    public final byte r;
    public final RectF s;
    public yk6 w;
    public gk6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public hta(int i, ule uleVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.I = t9f.w0;
        this.J = new oca(this, (byte) 3);
        this.O = "";
        this.H = uleVar;
        this.r = i;
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(21.0f));
        this.n = new sd0((ule) null);
        bwa bwaVar = new bwa(context);
        this.d = bwaVar;
        ex7.i(bwaVar);
        bwaVar.setTextSize(16);
        ane.W(bwaVar, yle.A6, uleVar);
        bwaVar.setTypeface(nm.o());
        bwaVar.setGravity(fj6.a0 ? 5 : 3);
        bwaVar.setScrollNonFitText(true);
        boolean z2 = fj6.a0;
        if (z) {
            addView(cg0Var, euh.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = fj6.a0;
            addView(bwaVar, euh.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            ane.X(textView, yle.u6, uleVar);
            textView.setGravity(fj6.a0 ? 5 : 3);
            boolean z4 = fj6.a0;
            addView(textView, euh.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(cg0Var, euh.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = fj6.a0;
            addView(bwaVar, euh.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        hta htaVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) > 1.0E-6d || Math.abs(this.M - d2) > 1.0E-6d || TextUtils.isEmpty(this.O)) {
            this.K = true;
            htaVar = this;
            Utilities.e.b(new gta(htaVar, d, d2, (byte) 0));
        } else {
            htaVar = this;
        }
        return htaVar.O;
    }

    public final void b(dc7 dc7Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        bwa bwaVar = this.d;
        cg0 cg0Var = this.c;
        ule uleVar = this.H;
        TextView textView = this.f;
        if (dc7Var != null && (message = dc7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            ane.x(this, drawable, yle.Wi, uleVar, PorterDuff.Mode.MULTIPLY);
            int u0 = yle.u0(yle.cj, uleVar);
            qw9 g0 = yle.g0(nm.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            wo2 wo2Var = new wo2(g0, drawable);
            int M = nm.M(42.0f);
            int M2 = nm.M(42.0f);
            wo2Var.h = M;
            wo2Var.n = M2;
            int M3 = nm.M(24.0f);
            int M4 = nm.M(24.0f);
            wo2Var.e = M3;
            wo2Var.f = M4;
            cg0Var.setImageDrawable(wo2Var);
            bwaVar.l(h50.f(bwaVar, mk7.w1(this.I).E1(gj3.n(dc7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = dc7Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), nm.q.x - nm.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = dc7Var.d1();
        if (dc7.z3(dc7Var.k)) {
            d1 = dc7.G1(dc7Var.k.fwd_from.from_id);
        }
        this.I = dc7Var.K1;
        String str2 = !TextUtils.isEmpty(dc7Var.k.media.address) ? dc7Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(dc7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.I;
            if (d1 > 0) {
                k2d b2 = mk7.w1(i).b2(Long.valueOf(d1));
                if (b2 != null) {
                    this.n = new sd0(0, b2);
                    charSequence = faf.r(b2);
                    cg0Var.g(b2, this.n);
                } else {
                    k3c k3cVar = dc7Var.k.media.geo;
                    charSequence = a(k3cVar.lat, k3cVar._long);
                    isEmpty = false;
                }
            } else {
                bxb O0 = mk7.w1(i).O0(Long.valueOf(-d1));
                if (O0 != null) {
                    sd0 sd0Var = new sd0(O0);
                    this.n = sd0Var;
                    charSequence = O0.title;
                    cg0Var.g(O0, sd0Var);
                } else {
                    k3c k3cVar2 = dc7Var.k.media.geo;
                    charSequence = a(k3cVar2.lat, k3cVar2._long);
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
                spannableString.setSpan(new xh6(bwaVar, nm.M(100.0f), 0, uleVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(dc7Var.k.media.title)) {
                charSequence = dc7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            ane.x(this, drawable2, yle.Wi, uleVar, PorterDuff.Mode.MULTIPLY);
            int u02 = yle.u0(yle.cj, uleVar);
            qw9 g02 = yle.g0(nm.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            wo2 wo2Var2 = new wo2(g02, drawable2);
            int M5 = nm.M(f);
            int M6 = nm.M(f);
            wo2Var2.h = M5;
            wo2Var2.n = M6;
            int M7 = nm.M(24.0f);
            int M8 = nm.M(24.0f);
            wo2Var2.e = M7;
            wo2Var2.f = M8;
            cg0Var.setImageDrawable(wo2Var2);
        }
        bwaVar.l(charSequence, false);
        double d = dc7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(dc7Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(fj6.M0(2131748415, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(fj6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + fj6.y(distanceTo, 0, null));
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
        yk6 yk6Var = this.w;
        if (yk6Var == null) {
            gk6 gk6Var = this.x;
            if (gk6Var == null) {
                return;
            }
            TLRPC.Message message = gk6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = yk6Var.c;
            i2 = yk6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.I).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = fj6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(nm.M(13.0f), nm.M(textView != null ? 18.0f : 12.0f), nm.M(43.0f), nm.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - nm.M(43.0f), nm.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - nm.M(13.0f), nm.M(textView == null ? 42.0f : 48.0f));
            }
            ule uleVar = this.H;
            int u0 = textView == null ? yle.u0(yle.hj, uleVar) : yle.u0(yle.bj, uleVar);
            yle.f2.setColor(u0);
            yle.z2.setColor(u0);
            int alpha = yle.f2.getAlpha();
            yle.f2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, yle.f2);
            yle.f2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, yle.f2);
            yle.f2.setAlpha(alpha);
            if (!z) {
                String C = fj6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (yle.z2.measureText(C) / 2.0f), nm.M(textView != null ? 37.0f : 31.0f), yle.z2);
                return;
            }
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (yle.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = yle.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(oq1.z(2, (int) rectF.centerX(), this.P), oq1.y(2, (int) rectF.centerY(), this.P), oq1.w(2, (int) rectF.centerX(), this.P), oq1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(nm.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-nm.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(yk6 yk6Var) {
        this.w = yk6Var;
        this.I = yk6Var.e;
        cg0 cg0Var = this.c;
        cg0Var.getImageReceiver().d = this.I;
        boolean D = gj3.D(yk6Var.a);
        int i = this.I;
        bwa bwaVar = this.d;
        if (D) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(yk6Var.a));
            if (b2 != null) {
                this.n.p(b2);
                bwaVar.l(jx2.m(0, b2.first_name, b2.last_name), false);
                cg0Var.g(b2, this.n);
                return;
            }
            return;
        }
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-yk6Var.a));
        if (O0 != null) {
            this.n.o(O0);
            bwaVar.l(O0.title, false);
            cg0Var.g(O0, this.n);
        }
    }

    @Override // rle
    public final void updateColors() {
        int u0;
        try {
            if (this.a == null || (u0 = yle.u0(yle.cj, this.H)) == this.b) {
                return;
            }
            this.b = u0;
            yle.G1(this.a, u0, false);
            yle.G1(this.a, u0, true);
            this.a.invalidateSelf();
            cg0 cg0Var = this.c;
            if (cg0Var != null) {
                cg0Var.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
