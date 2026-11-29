// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class a4b extends FrameLayout implements tqb {
    public final Window a;
    public final pg0 b;
    public final pg0 c;
    public final ql1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final xt8 h;
    public final ArrayList n;
    public c4b r;
    public final int s;

    public a4b(Context context, int i, og0 og0Var, wqb wqbVar) {
        super(context);
        pg0 pg0Var;
        this.n = new ArrayList();
        final byte b = 0;
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        final byte b2 = 1;
        LinearLayout j = mk9.j(context, 1);
        this.h = new xt8(context, (byte) 12);
        ql1 ql1Var = new ql1(getContext(), wqbVar);
        this.d = ql1Var;
        d99 d99Var = new d99();
        TextView textView = ql1Var.d;
        textView.setOnTouchListener(d99Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: w3b
            public final /* synthetic */ a4b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                a4b a4bVar = this.b;
                switch (b3) {
                    case 0:
                        a4bVar.h(true);
                        break;
                    case 1:
                        a4bVar.c();
                        break;
                    default:
                        a4bVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new ar3(getContext(), wqbVar);
            pg0 ar3Var = new ar3(getContext(), wqbVar);
            this.c = ar3Var;
            ar3Var.u0.E = true;
            pg0Var = ar3Var;
        } else if (i == 2) {
            this.b = new ata(getContext(), wqbVar);
            pg0 ataVar = new ata(getContext(), wqbVar);
            this.c = ataVar;
            ataVar.u0.E = true;
            pg0Var = ataVar;
        } else if (i == 3) {
            lf0 lf0Var = new lf0(getContext(), null);
            lf0Var.x0 = true;
            lf0Var.y0 = true;
            this.b = lf0Var;
            pg0 o66Var = new o66(getContext(), null);
            this.c = o66Var;
            o66Var.u0.E = true;
            pg0Var = o66Var;
        } else if (i == 4) {
            eta etaVar = new eta(getContext());
            this.b = etaVar;
            etaVar.u0.F = true;
            dg8 dg8Var = new dg8(getContext());
            dg8Var.N1 = -1;
            dg8Var.O1 = new RectF();
            dg8Var.Q1 = hm.L(9.0f);
            dg8Var.R1 = hm.L(13.0f);
            dg8Var.S1 = new String[101];
            dg8Var.U1 = 1.0f;
            dg8Var.V1 = 0;
            dg8Var.W1 = -1;
            dg8Var.X1 = -1;
            for (int i2 = 1; i2 <= 100; i2++) {
                dg8Var.S1[i2] = bq1.n(i2, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            dg8Var.P1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            dg8Var.i1 = true;
            this.c = dg8Var;
            pg0Var = dg8Var;
        } else if (i != 5) {
            this.b = new o66(getContext(), null);
            pg0 o66Var2 = new o66(getContext(), null);
            this.c = o66Var2;
            o66Var2.u0.E = true;
            pg0Var = o66Var2;
        } else {
            this.b = new n66(getContext(), null);
            pg0 n66Var = new n66(getContext(), null);
            this.c = n66Var;
            n66Var.u0.E = true;
            pg0Var = n66Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = og0Var;
        pg0Var.a = og0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(pg0Var);
        frameLayout.addView(pg0Var.u0, -2, -2);
        frameLayout.addView(radialProgressView, dve.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, dve.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        asb.X(textView2, brb.s5, wqbVar);
        this.b.setDateSelectionListener(new eha(this, (byte) 14));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new d99());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) { // from class: w3b
            public final /* synthetic */ a4b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                a4b a4bVar = this.b;
                switch (b32) {
                    case 0:
                        a4bVar.h(true);
                        break;
                    case 1:
                        a4bVar.c();
                        break;
                    default:
                        a4bVar.c.c(false);
                        break;
                }
            }
        });
        pg0Var.u0.setOnClickListener(new View.OnClickListener(this) { // from class: w3b
            public final /* synthetic */ a4b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                a4b a4bVar = this.b;
                switch (b32) {
                    case 0:
                        a4bVar.h(true);
                        break;
                    case 1:
                        a4bVar.c();
                        break;
                    default:
                        a4bVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        pg0Var.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, dve.c(52.0f, -1));
        j.addView(frameLayout, dve.c(-2.0f, -1));
        j.addView(this.h, dve.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
        if (this.s == 4) {
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            j.setClipChildren(false);
            j.setClipToPadding(false);
        }
        addView(j);
    }

    public final ValueAnimator a(long j, boolean z) {
        Window window = this.a;
        if (window != null) {
            window.setFlags(16, 16);
        }
        pg0 pg0Var = this.b;
        pg0Var.K = false;
        pg0 pg0Var2 = this.c;
        pg0Var2.K = false;
        pg0Var.z0 = (byte) 2;
        pg0Var2.z0 = (byte) 1;
        final a6c a6cVar = new a6c();
        ul1 ul1Var = pg0Var.h0;
        a6cVar.b = ul1Var.l;
        a6cVar.a = ul1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        a6cVar.c = this.r.d.b[binarySearch];
        pg0Var2.setVisibility(0);
        pg0Var2.A0 = a6cVar;
        pg0Var.A0 = a6cVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((nl1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((nl1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((nl1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((nl1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = pg0Var.x;
        final float f3 = (f - f2) / (pg0Var.w - f2);
        pg0Var.q(a6cVar);
        pg0Var2.q(a6cVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: x3b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                a4b a4bVar = a4b.this;
                pg0 pg0Var3 = a4bVar.b;
                float f6 = pg0Var3.G0;
                ul1 ul1Var2 = pg0Var3.h0;
                float f7 = ul1Var2.l;
                float f8 = ul1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - pg0.l1;
                RectF rectF = pg0Var3.I0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                a6c a6cVar2 = a6cVar;
                a6cVar2.e = height;
                a6cVar2.d = (pg0Var3.H0 * a6cVar2.c) - f9;
                a6cVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pg0 pg0Var4 = a4bVar.c;
                pg0Var4.invalidate();
                pg0Var4.q(a6cVar2);
                pg0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new aa4());
        return ofFloat;
    }

    public final void d() {
        ol1 ol1Var;
        ArrayList arrayList;
        int i;
        pg0 pg0Var = this.b;
        pg0Var.G();
        pg0Var.invalidate();
        pg0 pg0Var2 = this.c;
        pg0Var2.G();
        pg0Var2.invalidate();
        ql1 ql1Var = this.d;
        ql1Var.a();
        ql1Var.invalidate();
        c4b c4bVar = this.r;
        if (c4bVar != null && (ol1Var = c4bVar.d) != null && (arrayList = ol1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((nl1) this.r.d.d.get(i2)).g < 0 || !brb.d1(((nl1) this.r.d.d.get(i2)).g)) {
                    double h = co2.h(brb.w0(null, brb.d6, false));
                    c4b c4bVar2 = this.r;
                    i = h < 0.5d ? ((nl1) c4bVar2.d.d.get(i2)).i : ((nl1) c4bVar2.d.d.get(i2)).h;
                } else {
                    i = brb.w0(null, ((nl1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    wl4 wl4Var = ((z3b) arrayList2.get(i2)).a;
                    wl4Var.getClass();
                    wl4Var.r = brb.w0(null, brb.d6, false);
                    wl4Var.w = -1;
                    wl4Var.s = i;
                    wl4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(brb.w0(null, brb.h6, false));
        this.f.setTextColor(brb.w0(null, brb.s5, false));
    }

    public final void e(c4b c4bVar, boolean z) {
        if (c4bVar != null) {
            String str = c4bVar.j;
            ql1 ql1Var = this.d;
            ql1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            pg0 pg0Var = this.b;
            pg0Var.setLandscape(z2);
            ArrayList arrayList = pg0Var.d;
            ul1 ul1Var = pg0Var.h0;
            pg0 pg0Var2 = this.c;
            pg0Var2.setLandscape(z2);
            this.r = c4bVar;
            boolean z3 = c4bVar.l;
            ArrayList arrayList2 = this.n;
            xt8 xt8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (z3 || c4bVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = c4bVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                xt8Var.removeAllViews();
                arrayList2.clear();
                pg0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            n46 n46Var = pg0Var.u0;
            boolean z4 = c4bVar.n;
            n46Var.a = z4;
            ql1Var.c(!z4);
            if (c4bVar.d == null && c4bVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(c4bVar);
                pg0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (pg0Var.D(c4bVar.d) && c4bVar.h) {
                ul1Var.k = 0.0f;
                ul1Var.l = 1.0f;
                ul1Var.a.A(true, false, false);
            }
            ql1Var.setUseWeekInterval(c4bVar.o);
            pg0Var.u0.setUseWeek(c4bVar.o);
            n46 n46Var2 = pg0Var.u0;
            n46Var2.G = this.r.g != null || this.s == 4;
            pg0Var2.u0.G = false;
            n46Var2.setEnabled(n46Var2.G);
            n46 n46Var3 = pg0Var2.u0;
            n46Var3.setEnabled(n46Var3.G);
            int size = arrayList.size();
            xt8Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    m66 m66Var = (m66) arrayList.get(i);
                    z3b z3bVar = new z3b(this, i);
                    z3bVar.b = m66Var;
                    String str3 = m66Var.a.d;
                    wl4 wl4Var = z3bVar.a;
                    wl4Var.setText(str3);
                    wl4Var.a(m66Var.n, false);
                    wl4Var.setOnTouchListener(new d99());
                    wl4Var.setOnClickListener(new y09(z3bVar, m66Var, (byte) 22));
                    wl4Var.setOnLongClickListener(new v0(z3bVar, m66Var, (byte) 7));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                pg0Var.t0 = Arrays.binarySearch(pg0Var.i0.a, j);
                pg0Var.v0 = true;
                pg0Var.u0.setVisibility(0);
                pg0Var.w0 = 1.0f;
                pg0Var.x((pg0Var.H0 * ul1Var.k) - pg0.l1);
                try {
                    pg0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                pg0Var.invalidate();
            }
            d();
            if (z) {
                pg0Var.z0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                a6c a6cVar = new a6c();
                pg0Var.A0 = a6cVar;
                a6cVar.f = 0.0f;
                ofFloat.addUpdateListener(new pia(this, (byte) 11));
                ofFloat.addListener(new y3b(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        pg0 pg0Var = this.b;
        long selectedDate = pg0Var.getSelectedDate();
        ol1 ol1Var = this.r.e;
        pg0 pg0Var2 = this.c;
        if (!z || pg0Var2.getVisibility() != 0) {
            pg0Var2.J(ol1Var, selectedDate);
        }
        pg0Var2.D(ol1Var);
        ArrayList arrayList2 = pg0Var2.d;
        Object[] objArr2 = 0;
        if (this.r.d.d.size() > 1) {
            int i = 0;
            int i2 = 0;
            while (true) {
                int size = this.r.d.d.size();
                arrayList = this.n;
                if (i >= size) {
                    break;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= ol1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((nl1) ol1Var.d.get(i3)).c.equals(((nl1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((z3b) arrayList.get(i)).a.b;
                        ((m66) arrayList2.get(i3)).n = z2;
                        ((m66) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((z3b) arrayList.get(i)).a.c = true;
                        ((z3b) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((z3b) arrayList.get(i)).a.c = false;
                    ((z3b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((z3b) arrayList.get(i4)).a.c = true;
                    ((z3b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        pg0Var.u0.setAlpha(0.0f);
        pg0Var.w0 = 0.0f;
        pg0Var.v0 = false;
        pg0Var.j1 = false;
        pg0Var2.G();
        ql1 ql1Var = this.d;
        if (!z) {
            pg0Var2.d();
            ql1Var.d(selectedDate, true);
        }
        pg0Var2.setHeader(ql1Var);
        pg0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new y3b(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        pg0Var.setVisibility(4);
        pg0Var2.setVisibility(0);
        pg0Var.z0 = (byte) 0;
        pg0Var2.z0 = (byte) 0;
        pg0Var.K = false;
        pg0Var2.K = true;
        ql1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        ol1 ol1Var;
        c4b c4bVar = this.r;
        if (c4bVar == null || (ol1Var = c4bVar.d) == null || ol1Var.a == null) {
            return;
        }
        ql1 ql1Var = this.d;
        TextView textView = ql1Var.d;
        pg0 pg0Var = this.b;
        ql1Var.b(pg0Var.getStartDate(), pg0Var.getEndDate());
        TextView textView2 = ql1Var.a;
        if (z) {
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.3f);
            textView2.setScaleY(0.3f);
            textView2.setPivotX(0.0f);
            textView2.setPivotY(0.0f);
            textView2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).start();
            textView.setAlpha(1.0f);
            textView.setTranslationX(0.0f);
            textView.setTranslationY(0.0f);
            textView.setScaleX(1.0f);
            textView.setScaleY(1.0f);
            textView.setPivotY(hm.L(40.0f));
            textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
        } else {
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView.setAlpha(0.0f);
        }
        pg0Var.u0.f.setAlpha(1.0f);
        pg0 pg0Var2 = this.c;
        pg0Var2.setHeader(null);
        long selectedDate = pg0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        pg0Var.setVisibility(0);
        pg0Var2.d();
        pg0Var2.setHeader(null);
        pg0Var.setHeader(ql1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new y3b(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                z3b z3bVar = (z3b) obj;
                z3bVar.a.animate().alpha(1.0f).start();
                z3bVar.a.c = true;
            }
            a.start();
            return;
        }
        pg0Var2.setVisibility(4);
        pg0Var.K = true;
        pg0Var2.K = false;
        pg0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            z3b z3bVar2 = (z3b) obj2;
            z3bVar2.a.setAlpha(1.0f);
            z3bVar2.a.c = true;
        }
    }

    @Override // tqb
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(c4b c4bVar) {
    }
}
