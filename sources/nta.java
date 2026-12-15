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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nta extends FrameLayout implements zxb {
    public final cyb E;
    public int F;
    public final jd7 G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public zv9 a;
    public int b;
    public final mf0 c;
    public final yva d;
    public int e;
    public final TextView f;
    public boolean h;
    public ad0 n;
    public final byte r;
    public final RectF s;
    public dk6 w;
    public lj6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public nta(int i, cyb cybVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.F = ilc.t0;
        this.G = new jd7(this, (byte) 29);
        this.L = "";
        this.E = cybVar;
        this.r = i;
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        this.n = new ad0((cyb) null);
        yva yvaVar = new yva(context);
        this.d = yvaVar;
        uv7.i(yvaVar);
        yvaVar.setTextSize(16);
        izb.W(yvaVar, gyb.A6, cybVar);
        yvaVar.setTypeface(bm.o());
        yvaVar.setGravity(ki6.a0 ? 5 : 3);
        yvaVar.setScrollNonFitText(true);
        boolean z2 = ki6.a0;
        if (z) {
            addView(mf0Var, l3f.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = ki6.a0;
            addView(yvaVar, l3f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            izb.X(textView, gyb.u6, cybVar);
            textView.setGravity(ki6.a0 ? 5 : 3);
            boolean z4 = ki6.a0;
            addView(textView, l3f.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(mf0Var, l3f.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = ki6.a0;
            addView(yvaVar, l3f.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        nta ntaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) > 1.0E-6d || Math.abs(this.J - d2) > 1.0E-6d || TextUtils.isEmpty(this.L)) {
            this.H = true;
            ntaVar = this;
            Utilities.e.b(new mta(ntaVar, d, d2, (byte) 0));
        } else {
            ntaVar = this;
        }
        return ntaVar.L;
    }

    public final void b(db7 db7Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        yva yvaVar = this.d;
        mf0 mf0Var = this.c;
        cyb cybVar = this.E;
        TextView textView = this.f;
        if (db7Var != null && (message = db7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            izb.x(this, drawable, gyb.Wi, cybVar, PorterDuff.Mode.MULTIPLY);
            int u0 = gyb.u0(gyb.cj, cybVar);
            zv9 f0 = gyb.f0(bm.M(42.0f), u0, u0);
            this.a = f0;
            this.b = u0;
            lp2 lp2Var = new lp2(f0, drawable);
            int M = bm.M(42.0f);
            int M2 = bm.M(42.0f);
            lp2Var.h = M;
            lp2Var.n = M2;
            int M3 = bm.M(24.0f);
            int M4 = bm.M(24.0f);
            lp2Var.e = M3;
            lp2Var.f = M4;
            mf0Var.setImageDrawable(lp2Var);
            yvaVar.l(o40.f(yvaVar, oj7.s1(this.F).A1(si3.n(db7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = db7Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), bm.q.x - bm.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long a1 = db7Var.a1();
        if (db7.n3(db7Var.k)) {
            a1 = db7.C1(db7Var.k.fwd_from.from_id);
        }
        this.F = db7Var.K1;
        String str2 = !TextUtils.isEmpty(db7Var.k.media.address) ? db7Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(db7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.F;
            if (a1 > 0) {
                TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(a1));
                if (X1 != null) {
                    this.n = new ad0(0, X1);
                    charSequence = wlc.r(X1);
                    mf0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = db7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-a1));
                if (M0 != null) {
                    ad0 ad0Var = new ad0(M0);
                    this.n = ad0Var;
                    charSequence = M0.title;
                    mf0Var.g(M0, ad0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = db7Var.k.media.geo;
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
                spannableString.setSpan(new th6(yvaVar, bm.M(100.0f), 0, cybVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(db7Var.k.media.title)) {
                charSequence = db7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            izb.x(this, drawable2, gyb.Wi, cybVar, PorterDuff.Mode.MULTIPLY);
            int u02 = gyb.u0(gyb.cj, cybVar);
            zv9 f02 = gyb.f0(bm.M(f), u02, u02);
            this.a = f02;
            this.b = u02;
            lp2 lp2Var2 = new lp2(f02, drawable2);
            int M5 = bm.M(f);
            int M6 = bm.M(f);
            lp2Var2.h = M5;
            lp2Var2.n = M6;
            int M7 = bm.M(24.0f);
            int M8 = bm.M(24.0f);
            lp2Var2.e = M7;
            lp2Var2.f = M8;
            mf0Var.setImageDrawable(lp2Var2);
        }
        yvaVar.l(charSequence, false);
        double d = db7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(db7Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(ki6.M0(2131748497, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(ki6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + ki6.y(distanceTo, 0, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm.f3(this.G);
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
        dk6 dk6Var = this.w;
        if (dk6Var == null) {
            lj6 lj6Var = this.x;
            if (lj6Var == null) {
                return;
            }
            TLRPC.Message message = lj6Var.b;
            int i3 = message.date;
            i2 = message.media.period;
            i = i3 + i2;
        } else {
            i = dk6Var.c;
            i2 = dk6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.F).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = ki6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(bm.M(13.0f), bm.M(textView != null ? 18.0f : 12.0f), bm.M(43.0f), bm.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - bm.M(43.0f), bm.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - bm.M(13.0f), bm.M(textView == null ? 42.0f : 48.0f));
            }
            cyb cybVar = this.E;
            int u0 = textView == null ? gyb.u0(gyb.hj, cybVar) : gyb.u0(gyb.bj, cybVar);
            gyb.f2.setColor(u0);
            gyb.z2.setColor(u0);
            int alpha = gyb.f2.getAlpha();
            gyb.f2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, gyb.f2);
            gyb.f2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, gyb.f2);
            gyb.f2.setAlpha(alpha);
            if (!z) {
                String C = ki6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (gyb.z2.measureText(C) / 2.0f), bm.M(textView != null ? 37.0f : 31.0f), gyb.z2);
                return;
            }
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (gyb.z2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = gyb.z2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(ds1.A(2, (int) rectF.centerX(), this.M), ds1.z(2, (int) rectF.centerY(), this.M), ds1.x(2, (int) rectF.centerX(), this.M), ds1.m(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-bm.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(dk6 dk6Var) {
        this.w = dk6Var;
        this.F = dk6Var.e;
        mf0 mf0Var = this.c;
        mf0Var.getImageReceiver().d = this.F;
        boolean D = si3.D(dk6Var.a);
        int i = this.F;
        yva yvaVar = this.d;
        if (D) {
            TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(dk6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                yvaVar.l(by2.m(0, X1.first_name, X1.last_name), false);
                mf0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-dk6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            yvaVar.l(M0.title, false);
            mf0Var.g(M0, this.n);
        }
    }

    @Override // zxb
    public final void updateColors() {
        int u0;
        try {
            if (this.a == null || (u0 = gyb.u0(gyb.cj, this.E)) == this.b) {
                return;
            }
            this.b = u0;
            gyb.F1(this.a, u0, false);
            gyb.F1(this.a, u0, true);
            this.a.invalidateSelf();
            mf0 mf0Var = this.c;
            if (mf0Var != null) {
                mf0Var.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
