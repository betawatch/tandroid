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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g1b extends FrameLayout implements c6c {
    public final f6c H;
    public int I;
    public final zi7 J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public w2a a;
    public int b;
    public final xf0 c;
    public final t3b d;
    public int e;
    public final TextView f;
    public boolean h;
    public ld0 n;
    public final byte r;
    public final RectF s;
    public ip6 w;
    public qo6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public g1b(int i, f6c f6cVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.I = ztc.w0;
        this.J = new zi7(this, (byte) 29);
        this.O = "";
        this.H = f6cVar;
        this.r = i;
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(21.0f));
        this.n = new ld0((f6c) null);
        t3b t3bVar = new t3b(context);
        this.d = t3bVar;
        v18.i(t3bVar);
        t3bVar.setTextSize(16);
        m7c.W(t3bVar, j6c.A6, f6cVar);
        t3bVar.setTypeface(cm.o());
        t3bVar.setGravity(on6.a0 ? 5 : 3);
        t3bVar.setScrollNonFitText(true);
        boolean z2 = on6.a0;
        if (z) {
            addView(xf0Var, zdf.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = on6.a0;
            addView(t3bVar, zdf.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            m7c.X(textView, j6c.u6, f6cVar);
            textView.setGravity(on6.a0 ? 5 : 3);
            boolean z4 = on6.a0;
            addView(textView, zdf.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(xf0Var, zdf.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = on6.a0;
            addView(t3bVar, zdf.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        g1b g1bVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) > 1.0E-6d || Math.abs(this.M - d2) > 1.0E-6d || TextUtils.isEmpty(this.O)) {
            this.K = true;
            g1bVar = this;
            Utilities.e.b(new f1b(g1bVar, d, d2, (byte) 0));
        } else {
            g1bVar = this;
        }
        return g1bVar.O;
    }

    public final void b(ug7 ug7Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        t3b t3bVar = this.d;
        xf0 xf0Var = this.c;
        f6c f6cVar = this.H;
        TextView textView = this.f;
        if (ug7Var != null && (message = ug7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            m7c.x(this, drawable, j6c.Wi, f6cVar, PorterDuff.Mode.MULTIPLY);
            int u0 = j6c.u0(j6c.cj, f6cVar);
            w2a f0 = j6c.f0(cm.M(42.0f), u0, u0);
            this.a = f0;
            this.b = u0;
            pq2 pq2Var = new pq2(f0, drawable);
            int M = cm.M(42.0f);
            int M2 = cm.M(42.0f);
            pq2Var.h = M;
            pq2Var.n = M2;
            int M3 = cm.M(24.0f);
            int M4 = cm.M(24.0f);
            pq2Var.e = M3;
            pq2Var.f = M4;
            xf0Var.setImageDrawable(pq2Var);
            t3bVar.l(y40.f(t3bVar, ep7.s1(this.I).A1(gl3.n(ug7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = ug7Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), cm.q.x - cm.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long a1 = ug7Var.a1();
        if (ug7.q3(ug7Var.k)) {
            a1 = ug7.C1(ug7Var.k.fwd_from.from_id);
        }
        this.I = ug7Var.K1;
        String str2 = !TextUtils.isEmpty(ug7Var.k.media.address) ? ug7Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(ug7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.I;
            if (a1 > 0) {
                TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(a1));
                if (X1 != null) {
                    this.n = new ld0(0, X1);
                    charSequence = muc.r(X1);
                    xf0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = ug7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-a1));
                if (M0 != null) {
                    ld0 ld0Var = new ld0(M0);
                    this.n = ld0Var;
                    charSequence = M0.title;
                    xf0Var.g(M0, ld0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = ug7Var.k.media.geo;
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
                spannableString.setSpan(new xm6(t3bVar, cm.M(100.0f), 0, f6cVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(ug7Var.k.media.title)) {
                charSequence = ug7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            m7c.x(this, drawable2, j6c.Wi, f6cVar, PorterDuff.Mode.MULTIPLY);
            int u02 = j6c.u0(j6c.cj, f6cVar);
            w2a f02 = j6c.f0(cm.M(f), u02, u02);
            this.a = f02;
            this.b = u02;
            pq2 pq2Var2 = new pq2(f02, drawable2);
            int M5 = cm.M(f);
            int M6 = cm.M(f);
            pq2Var2.h = M5;
            pq2Var2.n = M6;
            int M7 = cm.M(24.0f);
            int M8 = cm.M(24.0f);
            pq2Var2.e = M7;
            pq2Var2.f = M8;
            xf0Var.setImageDrawable(pq2Var2);
        }
        t3bVar.l(charSequence, false);
        double d = ug7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(ug7Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(on6.M0(2131748461, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(on6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + on6.y(distanceTo, 0, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cm.f3(this.J);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm.r(this.J);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        ip6 ip6Var = this.w;
        if (ip6Var == null) {
            qo6 qo6Var = this.x;
            if (qo6Var == null) {
                return;
            }
            TLRPC.Message message = qo6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = ip6Var.c;
            i2 = ip6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.I).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = on6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(cm.M(13.0f), cm.M(textView != null ? 18.0f : 12.0f), cm.M(43.0f), cm.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - cm.M(43.0f), cm.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - cm.M(13.0f), cm.M(textView == null ? 42.0f : 48.0f));
            }
            f6c f6cVar = this.H;
            int u0 = textView == null ? j6c.u0(j6c.hj, f6cVar) : j6c.u0(j6c.bj, f6cVar);
            j6c.f2.setColor(u0);
            j6c.z2.setColor(u0);
            int alpha = j6c.f2.getAlpha();
            j6c.f2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, j6c.f2);
            j6c.f2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, j6c.f2);
            j6c.f2.setAlpha(alpha);
            if (!z) {
                String C = on6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (j6c.z2.measureText(C) / 2.0f), cm.M(textView != null ? 37.0f : 31.0f), j6c.z2);
                return;
            }
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (j6c.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = j6c.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(fr1.z(2, (int) rectF.centerX(), this.P), fr1.y(2, (int) rectF.centerY(), this.P), fr1.w(2, (int) rectF.centerX(), this.P), fr1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cm.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-cm.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(ip6 ip6Var) {
        this.w = ip6Var;
        this.I = ip6Var.e;
        xf0 xf0Var = this.c;
        xf0Var.getImageReceiver().d = this.I;
        boolean D = gl3.D(ip6Var.a);
        int i = this.I;
        t3b t3bVar = this.d;
        if (D) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(ip6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                t3bVar.l(gz2.m(0, X1.first_name, X1.last_name), false);
                xf0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-ip6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            t3bVar.l(M0.title, false);
            xf0Var.g(M0, this.n);
        }
    }

    @Override // c6c
    public final void updateColors() {
        int u0;
        try {
            if (this.a == null || (u0 = j6c.u0(j6c.cj, this.H)) == this.b) {
                return;
            }
            this.b = u0;
            j6c.F1(this.a, u0, false);
            j6c.F1(this.a, u0, true);
            this.a.invalidateSelf();
            xf0 xf0Var = this.c;
            if (xf0Var != null) {
                xf0Var.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
