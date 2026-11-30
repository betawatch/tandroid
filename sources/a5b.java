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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class a5b extends FrameLayout implements qrb {
    public final Window a;
    public final pf0 b;
    public final pf0 c;
    public final sk1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final xu8 h;
    public final ArrayList n;
    public c5b r;
    public final int s;

    public a5b(Context context, int i, of0 of0Var, trb trbVar) {
        super(context);
        pf0 pf0Var;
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
        LinearLayout i2 = jl9.i(context, 1);
        this.h = new xu8(context, (byte) 12);
        sk1 sk1Var = new sk1(getContext(), trbVar);
        this.d = sk1Var;
        aa9 aa9Var = new aa9();
        TextView textView = sk1Var.d;
        textView.setOnTouchListener(aa9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: w4b
            public final /* synthetic */ a5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                a5b a5bVar = this.b;
                switch (b3) {
                    case 0:
                        a5bVar.h(true);
                        break;
                    case 1:
                        a5bVar.c();
                        break;
                    default:
                        a5bVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new gq3(getContext(), trbVar);
            pf0 gq3Var = new gq3(getContext(), trbVar);
            this.c = gq3Var;
            gq3Var.u0.E = true;
            pf0Var = gq3Var;
        } else if (i == 2) {
            this.b = new zta(getContext(), trbVar);
            pf0 ztaVar = new zta(getContext(), trbVar);
            this.c = ztaVar;
            ztaVar.u0.E = true;
            pf0Var = ztaVar;
        } else if (i == 3) {
            le0 le0Var = new le0(getContext(), null);
            le0Var.x0 = true;
            le0Var.y0 = true;
            this.b = le0Var;
            pf0 x66Var = new x66(getContext(), null);
            this.c = x66Var;
            x66Var.u0.E = true;
            pf0Var = x66Var;
        } else if (i == 4) {
            dua duaVar = new dua(getContext());
            this.b = duaVar;
            duaVar.u0.F = true;
            bh8 bh8Var = new bh8(getContext());
            bh8Var.N1 = -1;
            bh8Var.O1 = new RectF();
            bh8Var.Q1 = hl.M(9.0f);
            bh8Var.R1 = hl.M(13.0f);
            bh8Var.S1 = new String[101];
            bh8Var.U1 = 1.0f;
            bh8Var.V1 = 0;
            bh8Var.W1 = -1;
            bh8Var.X1 = -1;
            for (int i3 = 1; i3 <= 100; i3++) {
                bh8Var.S1[i3] = dp1.n(i3, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            bh8Var.P1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            bh8Var.i1 = true;
            this.c = bh8Var;
            pf0Var = bh8Var;
        } else if (i != 5) {
            this.b = new x66(getContext(), null);
            pf0 x66Var2 = new x66(getContext(), null);
            this.c = x66Var2;
            x66Var2.u0.E = true;
            pf0Var = x66Var2;
        } else {
            this.b = new w66(getContext(), null);
            pf0 w66Var = new w66(getContext(), null);
            this.c = w66Var;
            w66Var.u0.E = true;
            pf0Var = w66Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = of0Var;
        pf0Var.a = of0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(pf0Var);
        frameLayout.addView(pf0Var.u0, -2, -2);
        frameLayout.addView(radialProgressView, rwe.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, rwe.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        vsb.X(textView2, xrb.s5, trbVar);
        this.b.setDateSelectionListener(new bna(this, (byte) 11));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new aa9());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) { // from class: w4b
            public final /* synthetic */ a5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                a5b a5bVar = this.b;
                switch (b32) {
                    case 0:
                        a5bVar.h(true);
                        break;
                    case 1:
                        a5bVar.c();
                        break;
                    default:
                        a5bVar.c.c(false);
                        break;
                }
            }
        });
        pf0Var.u0.setOnClickListener(new View.OnClickListener(this) { // from class: w4b
            public final /* synthetic */ a5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                a5b a5bVar = this.b;
                switch (b32) {
                    case 0:
                        a5bVar.h(true);
                        break;
                    case 1:
                        a5bVar.c();
                        break;
                    default:
                        a5bVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        pf0Var.setVisibility(4);
        this.b.setHeader(this.d);
        i2.addView(this.d, rwe.c(52.0f, -1));
        i2.addView(frameLayout, rwe.c(-2.0f, -1));
        i2.addView(this.h, rwe.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
        if (this.s == 4) {
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            i2.setClipChildren(false);
            i2.setClipToPadding(false);
        }
        addView(i2);
    }

    public final ValueAnimator a(long j, boolean z) {
        Window window = this.a;
        if (window != null) {
            window.setFlags(16, 16);
        }
        pf0 pf0Var = this.b;
        pf0Var.K = false;
        pf0 pf0Var2 = this.c;
        pf0Var2.K = false;
        pf0Var.z0 = (byte) 2;
        pf0Var2.z0 = (byte) 1;
        final x6c x6cVar = new x6c();
        wk1 wk1Var = pf0Var.h0;
        x6cVar.b = wk1Var.l;
        x6cVar.a = wk1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        x6cVar.c = this.r.d.b[binarySearch];
        pf0Var2.setVisibility(0);
        pf0Var2.A0 = x6cVar;
        pf0Var.A0 = x6cVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((pk1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((pk1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((pk1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((pk1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = pf0Var.x;
        final float f3 = (f - f2) / (pf0Var.w - f2);
        pf0Var.q(x6cVar);
        pf0Var2.q(x6cVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: x4b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                a5b a5bVar = a5b.this;
                pf0 pf0Var3 = a5bVar.b;
                float f6 = pf0Var3.G0;
                wk1 wk1Var2 = pf0Var3.h0;
                float f7 = wk1Var2.l;
                float f8 = wk1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - pf0.l1;
                RectF rectF = pf0Var3.I0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                x6c x6cVar2 = x6cVar;
                x6cVar2.e = height;
                x6cVar2.d = (pf0Var3.H0 * x6cVar2.c) - f9;
                x6cVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf0 pf0Var4 = a5bVar.c;
                pf0Var4.invalidate();
                pf0Var4.q(x6cVar2);
                pf0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new i94());
        return ofFloat;
    }

    public final void d() {
        qk1 qk1Var;
        ArrayList arrayList;
        int i;
        pf0 pf0Var = this.b;
        pf0Var.G();
        pf0Var.invalidate();
        pf0 pf0Var2 = this.c;
        pf0Var2.G();
        pf0Var2.invalidate();
        sk1 sk1Var = this.d;
        sk1Var.a();
        sk1Var.invalidate();
        c5b c5bVar = this.r;
        if (c5bVar != null && (qk1Var = c5bVar.d) != null && (arrayList = qk1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((pk1) this.r.d.d.get(i2)).g < 0 || !xrb.d1(((pk1) this.r.d.d.get(i2)).g)) {
                    double h = fn2.h(xrb.w0(null, xrb.d6, false));
                    c5b c5bVar2 = this.r;
                    i = h < 0.5d ? ((pk1) c5bVar2.d.d.get(i2)).i : ((pk1) c5bVar2.d.d.get(i2)).h;
                } else {
                    i = xrb.w0(null, ((pk1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    tl4 tl4Var = ((z4b) arrayList2.get(i2)).a;
                    tl4Var.getClass();
                    tl4Var.r = xrb.w0(null, xrb.d6, false);
                    tl4Var.w = -1;
                    tl4Var.s = i;
                    tl4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(xrb.w0(null, xrb.h6, false));
        this.f.setTextColor(xrb.w0(null, xrb.s5, false));
    }

    public final void e(c5b c5bVar, boolean z) {
        if (c5bVar != null) {
            String str = c5bVar.j;
            sk1 sk1Var = this.d;
            sk1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            pf0 pf0Var = this.b;
            pf0Var.setLandscape(z2);
            ArrayList arrayList = pf0Var.d;
            wk1 wk1Var = pf0Var.h0;
            pf0 pf0Var2 = this.c;
            pf0Var2.setLandscape(z2);
            this.r = c5bVar;
            boolean z3 = c5bVar.l;
            ArrayList arrayList2 = this.n;
            xu8 xu8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            byte b = 8;
            TextView textView = this.f;
            if (z3 || c5bVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = c5bVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                xu8Var.removeAllViews();
                arrayList2.clear();
                pf0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            v46 v46Var = pf0Var.u0;
            boolean z4 = c5bVar.n;
            v46Var.a = z4;
            sk1Var.c(!z4);
            if (c5bVar.d == null && c5bVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(c5bVar);
                pf0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (pf0Var.D(c5bVar.d) && c5bVar.h) {
                wk1Var.k = 0.0f;
                wk1Var.l = 1.0f;
                wk1Var.a.A(true, false, false);
            }
            sk1Var.setUseWeekInterval(c5bVar.o);
            pf0Var.u0.setUseWeek(c5bVar.o);
            v46 v46Var2 = pf0Var.u0;
            v46Var2.G = this.r.g != null || this.s == 4;
            pf0Var2.u0.G = false;
            v46Var2.setEnabled(v46Var2.G);
            v46 v46Var3 = pf0Var2.u0;
            v46Var3.setEnabled(v46Var3.G);
            int size = arrayList.size();
            xu8Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    v66 v66Var = (v66) arrayList.get(i);
                    z4b z4bVar = new z4b(this, i);
                    z4bVar.b = v66Var;
                    String str3 = v66Var.a.d;
                    tl4 tl4Var = z4bVar.a;
                    tl4Var.setText(str3);
                    tl4Var.a(v66Var.n, false);
                    tl4Var.setOnTouchListener(new aa9());
                    tl4Var.setOnClickListener(new b19(z4bVar, v66Var, (byte) 23));
                    tl4Var.setOnLongClickListener(new v0(z4bVar, v66Var, b));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                pf0Var.t0 = Arrays.binarySearch(pf0Var.i0.a, j);
                pf0Var.v0 = true;
                pf0Var.u0.setVisibility(0);
                pf0Var.w0 = 1.0f;
                pf0Var.x((pf0Var.H0 * wk1Var.k) - pf0.l1);
                try {
                    pf0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                pf0Var.invalidate();
            }
            d();
            if (z) {
                pf0Var.z0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                x6c x6cVar = new x6c();
                pf0Var.A0 = x6cVar;
                x6cVar.f = 0.0f;
                ofFloat.addUpdateListener(new opa(this, (byte) 9));
                ofFloat.addListener(new y4b(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        pf0 pf0Var = this.b;
        long selectedDate = pf0Var.getSelectedDate();
        qk1 qk1Var = this.r.e;
        pf0 pf0Var2 = this.c;
        if (!z || pf0Var2.getVisibility() != 0) {
            pf0Var2.J(qk1Var, selectedDate);
        }
        pf0Var2.D(qk1Var);
        ArrayList arrayList2 = pf0Var2.d;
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
                    if (i3 >= qk1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((pk1) qk1Var.d.get(i3)).c.equals(((pk1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((z4b) arrayList.get(i)).a.b;
                        ((v66) arrayList2.get(i3)).n = z2;
                        ((v66) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((z4b) arrayList.get(i)).a.c = true;
                        ((z4b) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((z4b) arrayList.get(i)).a.c = false;
                    ((z4b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((z4b) arrayList.get(i4)).a.c = true;
                    ((z4b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        pf0Var.u0.setAlpha(0.0f);
        pf0Var.w0 = 0.0f;
        pf0Var.v0 = false;
        pf0Var.j1 = false;
        pf0Var2.G();
        sk1 sk1Var = this.d;
        if (!z) {
            pf0Var2.d();
            sk1Var.d(selectedDate, true);
        }
        pf0Var2.setHeader(sk1Var);
        pf0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new y4b(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        pf0Var.setVisibility(4);
        pf0Var2.setVisibility(0);
        pf0Var.z0 = (byte) 0;
        pf0Var2.z0 = (byte) 0;
        pf0Var.K = false;
        pf0Var2.K = true;
        sk1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        qk1 qk1Var;
        c5b c5bVar = this.r;
        if (c5bVar == null || (qk1Var = c5bVar.d) == null || qk1Var.a == null) {
            return;
        }
        sk1 sk1Var = this.d;
        TextView textView = sk1Var.d;
        pf0 pf0Var = this.b;
        sk1Var.b(pf0Var.getStartDate(), pf0Var.getEndDate());
        TextView textView2 = sk1Var.a;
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
            textView.setPivotY(hl.M(40.0f));
            textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
        } else {
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView.setAlpha(0.0f);
        }
        pf0Var.u0.f.setAlpha(1.0f);
        pf0 pf0Var2 = this.c;
        pf0Var2.setHeader(null);
        long selectedDate = pf0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        pf0Var.setVisibility(0);
        pf0Var2.d();
        pf0Var2.setHeader(null);
        pf0Var.setHeader(sk1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new y4b(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                z4b z4bVar = (z4b) obj;
                z4bVar.a.animate().alpha(1.0f).start();
                z4bVar.a.c = true;
            }
            a.start();
            return;
        }
        pf0Var2.setVisibility(4);
        pf0Var.K = true;
        pf0Var2.K = false;
        pf0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            z4b z4bVar2 = (z4b) obj2;
            z4bVar2.a.setAlpha(1.0f);
            z4bVar2.a.c = true;
        }
    }

    @Override // qrb
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(c5b c5bVar) {
    }

    public void c() {
    }

    public void f() {
    }
}
