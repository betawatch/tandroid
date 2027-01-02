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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sha extends FrameLayout implements xue {
    public final ave H;
    public int I;
    public final wq9 J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public km9 a;
    public int b;
    public final vf0 c;
    public final nka d;
    public int e;
    public final TextView f;
    public boolean h;
    public md0 n;
    public final byte r;
    public final RectF s;
    public cf6 w;
    public le6 x;
    public final Location y;

    /* JADX WARN: Multi-variable type inference failed */
    public sha(int i, ave aveVar, Context context, boolean z) {
        super(context);
        this.s = new RectF();
        this.y = new Location("network");
        this.I = yhf.w0;
        this.J = new wq9(this, (byte) 6);
        this.O = "";
        this.H = aveVar;
        this.r = i;
        vf0 vf0Var = new vf0(context);
        this.c = vf0Var;
        vf0Var.setRoundRadius(pm.M(21.0f));
        this.n = new md0((ave) null);
        nka nkaVar = new nka(context);
        this.d = nkaVar;
        jq7.i(nkaVar);
        nkaVar.setTextSize(16);
        fwe.W(nkaVar, eve.A6, aveVar);
        nkaVar.setTypeface(pm.o());
        nkaVar.setGravity(md6.a0 ? 5 : 3);
        nkaVar.setScrollNonFitText(true);
        boolean z2 = md6.a0;
        if (z) {
            addView(vf0Var, f2i.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 12.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z3 = md6.a0;
            addView(nkaVar, f2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? i : 73.0f, 12.0f, z3 ? 73.0f : 16.0f, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            fwe.X(textView, eve.u6, aveVar);
            textView.setGravity(md6.a0 ? 5 : 3);
            boolean z4 = md6.a0;
            addView(textView, f2i.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i : 73.0f, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            addView(vf0Var, f2i.d(42, 42.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 15.0f, 6.0f, z2 ? 15.0f : 0.0f, 0.0f));
            boolean z5 = md6.a0;
            addView(nkaVar, f2i.d(-2, -2.0f, (z5 ? 5 : 3) | 48, z5 ? i : 74.0f, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        sha shaVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) > 1.0E-6d || Math.abs(this.M - d2) > 1.0E-6d || TextUtils.isEmpty(this.O)) {
            this.K = true;
            shaVar = this;
            Utilities.e.b(new rha(shaVar, d, d2, (byte) 0));
        } else {
            shaVar = this;
        }
        return shaVar.O;
    }

    public final void b(n57 n57Var, Location location, boolean z) {
        float f;
        CharSequence charSequence;
        a9c a9cVar;
        nka nkaVar = this.d;
        vf0 vf0Var = this.c;
        ave aveVar = this.H;
        TextView textView = this.f;
        if (n57Var != null && (a9cVar = n57Var.k) != null && a9cVar.local_id == -1) {
            Drawable drawable = getResources().getDrawable(R.drawable.pin);
            fwe.x(this, drawable, eve.Wi, aveVar, PorterDuff.Mode.MULTIPLY);
            int u0 = eve.u0(eve.cj, aveVar);
            km9 g0 = eve.g0(pm.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            mm2 mm2Var = new mm2(g0, drawable);
            int M = pm.M(42.0f);
            int M2 = pm.M(42.0f);
            mm2Var.h = M;
            mm2Var.n = M2;
            int M3 = pm.M(24.0f);
            int M4 = pm.M(24.0f);
            mm2Var.e = M3;
            mm2Var.f = M4;
            vf0Var.setImageDrawable(mm2Var);
            nkaVar.l(b50.f(nkaVar, rd7.w1(this.I).E1(pth.n(n57Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str = n57Var.k.media.address;
            this.e = new StaticLayout(str, textView.getPaint(), pm.q.x - pm.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = n57Var.d1();
        if (n57.z3(n57Var.k)) {
            d1 = n57.G1(n57Var.k.fwd_from.from_id);
        }
        this.I = n57Var.K1;
        String str2 = !TextUtils.isEmpty(n57Var.k.media.address) ? n57Var.k.media.address : null;
        boolean isEmpty = TextUtils.isEmpty(n57Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            f = 42.0f;
            int i = this.I;
            if (d1 > 0) {
                w8d b2 = rd7.w1(i).b2(Long.valueOf(d1));
                if (b2 != null) {
                    this.n = new md0(0, b2);
                    charSequence = hif.r(b2);
                    vf0Var.h(b2, this.n);
                } else {
                    dwb dwbVar = n57Var.k.media.geo;
                    charSequence = a(dwbVar.lat, dwbVar._long);
                    isEmpty = false;
                }
            } else {
                jlb O0 = rd7.w1(i).O0(Long.valueOf(-d1));
                if (O0 != null) {
                    md0 md0Var = new md0(O0);
                    this.n = md0Var;
                    charSequence = O0.title;
                    vf0Var.h(O0, md0Var);
                } else {
                    dwb dwbVar2 = n57Var.k.media.geo;
                    charSequence = a(dwbVar2.lat, dwbVar2._long);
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
                spannableString.setSpan(new hc6(nkaVar, pm.M(100.0f), 0, aveVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(n57Var.k.media.title)) {
                charSequence = n57Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(R.drawable.pin);
            fwe.x(this, drawable2, eve.Wi, aveVar, PorterDuff.Mode.MULTIPLY);
            int u02 = eve.u0(eve.cj, aveVar);
            km9 g02 = eve.g0(pm.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            mm2 mm2Var2 = new mm2(g02, drawable2);
            int M5 = pm.M(f);
            int M6 = pm.M(f);
            mm2Var2.h = M5;
            mm2Var2.n = M6;
            int M7 = pm.M(24.0f);
            int M8 = pm.M(24.0f);
            mm2Var2.e = M7;
            mm2Var2.f = M8;
            vf0Var.setImageDrawable(mm2Var2);
        }
        nkaVar.l(charSequence, false);
        double d = n57Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(n57Var.k.media.geo._long);
        if (location == null) {
            if (str2 != null) {
                textView.setText(str2);
                return;
            } else if (z) {
                textView.setText("");
                return;
            } else {
                textView.setText(md6.M0(2131748415, null));
                return;
            }
        }
        float distanceTo = location2.distanceTo(location);
        if (str2 == null) {
            textView.setText(md6.y(distanceTo, 0, null));
            return;
        }
        textView.setText(str2 + " - " + md6.y(distanceTo, 0, null));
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
        cf6 cf6Var = this.w;
        if (cf6Var == null) {
            le6 le6Var = this.x;
            if (le6Var == null) {
                return;
            }
            a9c a9cVar = le6Var.b;
            int i3 = a9cVar.date;
            i2 = a9cVar.media.period;
            i = i3 + i2;
        } else {
            i = cf6Var.c;
            i2 = cf6Var.d;
        }
        int i4 = i;
        boolean z = i2 == Integer.MAX_VALUE;
        int currentTime = ConnectionsManager.getInstance(this.I).getCurrentTime();
        if (i4 >= currentTime || z) {
            float abs = z ? 1.0f : Math.abs(i4 - currentTime) / i2;
            boolean z2 = md6.a0;
            TextView textView = this.f;
            RectF rectF = this.s;
            if (z2) {
                rectF.set(pm.M(13.0f), pm.M(textView != null ? 18.0f : 12.0f), pm.M(43.0f), pm.M(textView == null ? 42.0f : 48.0f));
            } else {
                rectF.set(getMeasuredWidth() - pm.M(43.0f), pm.M(textView != null ? 18.0f : 12.0f), getMeasuredWidth() - pm.M(13.0f), pm.M(textView == null ? 42.0f : 48.0f));
            }
            ave aveVar = this.H;
            int u0 = textView == null ? eve.u0(eve.hj, aveVar) : eve.u0(eve.bj, aveVar);
            eve.f2.setColor(u0);
            eve.z2.setColor(u0);
            int alpha = eve.f2.getAlpha();
            eve.f2.setAlpha((int) (alpha * 0.2f));
            canvas.drawArc(rectF, -90.0f, 360.0f, false, eve.f2);
            eve.f2.setAlpha(alpha);
            canvas.drawArc(rectF, -90.0f, abs * (-360.0f), false, eve.f2);
            eve.f2.setAlpha(alpha);
            if (!z) {
                String C = md6.C(i4 - currentTime);
                canvas.drawText(C, rectF.centerX() - (eve.z2.measureText(C) / 2.0f), pm.M(textView != null ? 37.0f : 31.0f), eve.z2);
                return;
            }
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(R.drawable.filled_location_forever).mutate();
            }
            if (eve.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = eve.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(op1.z(2, (int) rectF.centerX(), this.P), op1.y(2, (int) rectF.centerY(), this.P), op1.w(2, (int) rectF.centerX(), this.P), op1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        TextView textView = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pm.M(textView != null ? 66.0f : 54.0f) + ((textView == null || this.h) ? 0 : (-pm.M(20.0f)) + this.e), TLObject.FLAG_30));
    }

    public void setDialog(cf6 cf6Var) {
        this.w = cf6Var;
        this.I = cf6Var.e;
        vf0 vf0Var = this.c;
        vf0Var.getImageReceiver().d = this.I;
        boolean D = pth.D(cf6Var.a);
        int i = this.I;
        nka nkaVar = this.d;
        if (D) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(cf6Var.a));
            if (b2 != null) {
                this.n.p(b2);
                nkaVar.l(wu2.m(0, b2.first_name, b2.last_name), false);
                vf0Var.h(b2, this.n);
                return;
            }
            return;
        }
        jlb O0 = rd7.w1(i).O0(Long.valueOf(-cf6Var.a));
        if (O0 != null) {
            this.n.o(O0);
            nkaVar.l(O0.title, false);
            vf0Var.h(O0, this.n);
        }
    }

    @Override // xue
    public final void updateColors() {
        int u0;
        try {
            if (this.a == null || (u0 = eve.u0(eve.cj, this.H)) == this.b) {
                return;
            }
            this.b = u0;
            eve.G1(this.a, u0, false);
            eve.G1(this.a, u0, true);
            this.a.invalidateSelf();
            vf0 vf0Var = this.c;
            if (vf0Var != null) {
                vf0Var.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
