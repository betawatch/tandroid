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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class qjb extends FrameLayout implements ypd {
    public final Window a;
    public final gi0 b;
    public final gi0 c;
    public final pn1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final l69 h;
    public final ArrayList n;
    public sjb r;
    public final int s;

    public qjb(Context context, int i, fi0 fi0Var, bqd bqdVar) {
        super(context);
        gi0 gi0Var;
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
        LinearLayout j = dd9.j(context, 1);
        this.h = new l69(context, (byte) 12);
        pn1 pn1Var = new pn1(getContext(), bqdVar);
        this.d = pn1Var;
        ym9 ym9Var = new ym9();
        TextView textView = pn1Var.d;
        textView.setOnTouchListener(ym9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: mjb
            public final /* synthetic */ qjb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                qjb qjbVar = this.b;
                switch (b3) {
                    case 0:
                        qjbVar.h(true);
                        break;
                    case 1:
                        qjbVar.c();
                        break;
                    default:
                        qjbVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new jw3(getContext(), bqdVar);
            gi0 jw3Var = new jw3(getContext(), bqdVar);
            this.c = jw3Var;
            jw3Var.x0.H = true;
            gi0Var = jw3Var;
        } else if (i == 2) {
            this.b = new k8b(getContext(), bqdVar);
            gi0 k8bVar = new k8b(getContext(), bqdVar);
            this.c = k8bVar;
            k8bVar.x0.H = true;
            gi0Var = k8bVar;
        } else if (i == 3) {
            dh0 dh0Var = new dh0(getContext(), null);
            dh0Var.A0 = true;
            dh0Var.B0 = true;
            this.b = dh0Var;
            gi0 oh6Var = new oh6(getContext(), null);
            this.c = oh6Var;
            oh6Var.x0.H = true;
            gi0Var = oh6Var;
        } else if (i == 4) {
            o8b o8bVar = new o8b(getContext());
            this.b = o8bVar;
            o8bVar.x0.I = true;
            nt8 nt8Var = new nt8(getContext());
            nt8Var.Q1 = -1;
            nt8Var.R1 = new RectF();
            nt8Var.T1 = an.M(9.0f);
            nt8Var.U1 = an.M(13.0f);
            nt8Var.V1 = new String[101];
            nt8Var.X1 = 1.0f;
            nt8Var.Y1 = 0;
            nt8Var.Z1 = -1;
            nt8Var.a2 = -1;
            for (int i2 = 1; i2 <= 100; i2++) {
                nt8Var.V1[i2] = wr1.o(i2, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            nt8Var.S1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            nt8Var.l1 = true;
            this.c = nt8Var;
            gi0Var = nt8Var;
        } else if (i != 5) {
            this.b = new oh6(getContext(), null);
            gi0 oh6Var2 = new oh6(getContext(), null);
            this.c = oh6Var2;
            oh6Var2.x0.H = true;
            gi0Var = oh6Var2;
        } else {
            this.b = new mh6(getContext(), null);
            gi0 mh6Var = new mh6(getContext(), null);
            this.c = mh6Var;
            mh6Var.x0.H = true;
            gi0Var = mh6Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = fi0Var;
        gi0Var.a = fi0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(gi0Var);
        frameLayout.addView(gi0Var.x0, -2, -2);
        frameLayout.addView(radialProgressView, hyg.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, hyg.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        hrd.X(textView2, fqd.m5, bqdVar);
        this.b.setDateSelectionListener(new vja(this, (byte) 17));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new ym9());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) { // from class: mjb
            public final /* synthetic */ qjb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                qjb qjbVar = this.b;
                switch (b32) {
                    case 0:
                        qjbVar.h(true);
                        break;
                    case 1:
                        qjbVar.c();
                        break;
                    default:
                        qjbVar.c.c(false);
                        break;
                }
            }
        });
        gi0Var.x0.setOnClickListener(new View.OnClickListener(this) { // from class: mjb
            public final /* synthetic */ qjb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                qjb qjbVar = this.b;
                switch (b32) {
                    case 0:
                        qjbVar.h(true);
                        break;
                    case 1:
                        qjbVar.c();
                        break;
                    default:
                        qjbVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        gi0Var.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, hyg.c(52.0f, -1));
        j.addView(frameLayout, hyg.c(-2.0f, -1));
        j.addView(this.h, hyg.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        gi0 gi0Var = this.b;
        gi0Var.N = false;
        gi0 gi0Var2 = this.c;
        gi0Var2.N = false;
        gi0Var.C0 = (byte) 2;
        gi0Var2.C0 = (byte) 1;
        final v5e v5eVar = new v5e();
        tn1 tn1Var = gi0Var.k0;
        v5eVar.b = tn1Var.l;
        v5eVar.a = tn1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        v5eVar.c = this.r.d.b[binarySearch];
        gi0Var2.setVisibility(0);
        gi0Var2.D0 = v5eVar;
        gi0Var.D0 = v5eVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((mn1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((mn1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((mn1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((mn1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = gi0Var.x;
        final float f3 = (f - f2) / (gi0Var.w - f2);
        gi0Var.q(v5eVar);
        gi0Var2.q(v5eVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: njb
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                qjb qjbVar = qjb.this;
                gi0 gi0Var3 = qjbVar.b;
                float f6 = gi0Var3.J0;
                tn1 tn1Var2 = gi0Var3.k0;
                float f7 = tn1Var2.l;
                float f8 = tn1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - gi0.o1;
                RectF rectF = gi0Var3.L0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                v5e v5eVar2 = v5eVar;
                v5eVar2.e = height;
                v5eVar2.d = (gi0Var3.K0 * v5eVar2.c) - f9;
                v5eVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi0 gi0Var4 = qjbVar.c;
                gi0Var4.invalidate();
                gi0Var4.q(v5eVar2);
                gi0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new eg4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        nn1 nn1Var;
        ArrayList arrayList;
        int i;
        gi0 gi0Var = this.b;
        gi0Var.G();
        gi0Var.invalidate();
        gi0 gi0Var2 = this.c;
        gi0Var2.G();
        gi0Var2.invalidate();
        pn1 pn1Var = this.d;
        pn1Var.a();
        pn1Var.invalidate();
        sjb sjbVar = this.r;
        if (sjbVar != null && (nn1Var = sjbVar.d) != null && (arrayList = nn1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((mn1) this.r.d.d.get(i2)).g < 0 || !fqd.e1(((mn1) this.r.d.d.get(i2)).g)) {
                    double h = fr2.h(fqd.v0(null, fqd.X5, false));
                    sjb sjbVar2 = this.r;
                    i = h < 0.5d ? ((mn1) sjbVar2.d.d.get(i2)).i : ((mn1) sjbVar2.d.d.get(i2)).h;
                } else {
                    i = fqd.v0(null, ((mn1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    gt4 gt4Var = ((pjb) arrayList2.get(i2)).a;
                    gt4Var.getClass();
                    gt4Var.r = fqd.v0(null, fqd.X5, false);
                    gt4Var.w = -1;
                    gt4Var.s = i;
                    gt4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(fqd.v0(null, fqd.b6, false));
        this.f.setTextColor(fqd.v0(null, fqd.m5, false));
    }

    public final void e(sjb sjbVar, boolean z) {
        if (sjbVar != null) {
            String str = sjbVar.j;
            pn1 pn1Var = this.d;
            pn1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            gi0 gi0Var = this.b;
            gi0Var.setLandscape(z2);
            ArrayList arrayList = gi0Var.d;
            tn1 tn1Var = gi0Var.k0;
            gi0 gi0Var2 = this.c;
            gi0Var2.setLandscape(z2);
            this.r = sjbVar;
            boolean z3 = sjbVar.l;
            ArrayList arrayList2 = this.n;
            l69 l69Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (z3 || sjbVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = sjbVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                l69Var.removeAllViews();
                arrayList2.clear();
                gi0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            lf6 lf6Var = gi0Var.x0;
            boolean z4 = sjbVar.n;
            lf6Var.a = z4;
            pn1Var.c(!z4);
            if (sjbVar.d == null && sjbVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(sjbVar);
                gi0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (gi0Var.D(sjbVar.d) && sjbVar.h) {
                tn1Var.k = 0.0f;
                tn1Var.l = 1.0f;
                tn1Var.a.A(true, false, false);
            }
            pn1Var.setUseWeekInterval(sjbVar.o);
            gi0Var.x0.setUseWeek(sjbVar.o);
            lf6 lf6Var2 = gi0Var.x0;
            lf6Var2.J = this.r.g != null || this.s == 4;
            gi0Var2.x0.J = false;
            lf6Var2.setEnabled(lf6Var2.J);
            lf6 lf6Var3 = gi0Var2.x0;
            lf6Var3.setEnabled(lf6Var3.J);
            int size = arrayList.size();
            l69Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    lh6 lh6Var = (lh6) arrayList.get(i);
                    pjb pjbVar = new pjb(this, i);
                    pjbVar.b = lh6Var;
                    String str3 = lh6Var.a.d;
                    gt4 gt4Var = pjbVar.a;
                    gt4Var.setText(str3);
                    gt4Var.a(lh6Var.n, false);
                    gt4Var.setOnTouchListener(new ym9());
                    gt4Var.setOnClickListener(new o59(pjbVar, lh6Var, (byte) 25));
                    gt4Var.setOnLongClickListener(new u0(pjbVar, lh6Var, (byte) 10));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                gi0Var.w0 = Arrays.binarySearch(gi0Var.l0.a, j);
                gi0Var.y0 = true;
                gi0Var.x0.setVisibility(0);
                gi0Var.z0 = 1.0f;
                gi0Var.x((gi0Var.K0 * tn1Var.k) - gi0.o1);
                try {
                    gi0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                gi0Var.invalidate();
            }
            d();
            if (z) {
                gi0Var.C0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                v5e v5eVar = new v5e();
                gi0Var.D0 = v5eVar;
                v5eVar.f = 0.0f;
                ofFloat.addUpdateListener(new gfa(this, (byte) 23));
                ofFloat.addListener(new ojb(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        gi0 gi0Var = this.b;
        long selectedDate = gi0Var.getSelectedDate();
        nn1 nn1Var = this.r.e;
        gi0 gi0Var2 = this.c;
        if (!z || gi0Var2.getVisibility() != 0) {
            gi0Var2.J(nn1Var, selectedDate);
        }
        gi0Var2.D(nn1Var);
        ArrayList arrayList2 = gi0Var2.d;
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
                    if (i3 >= nn1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((mn1) nn1Var.d.get(i3)).c.equals(((mn1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((pjb) arrayList.get(i)).a.b;
                        ((lh6) arrayList2.get(i3)).n = z2;
                        ((lh6) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((pjb) arrayList.get(i)).a.c = true;
                        ((pjb) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((pjb) arrayList.get(i)).a.c = false;
                    ((pjb) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((pjb) arrayList.get(i4)).a.c = true;
                    ((pjb) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        gi0Var.x0.setAlpha(0.0f);
        gi0Var.z0 = 0.0f;
        gi0Var.y0 = false;
        gi0Var.m1 = false;
        gi0Var2.G();
        pn1 pn1Var = this.d;
        if (!z) {
            gi0Var2.d();
            pn1Var.d(selectedDate, true);
        }
        gi0Var2.setHeader(pn1Var);
        gi0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new ojb(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        gi0Var.setVisibility(4);
        gi0Var2.setVisibility(0);
        gi0Var.C0 = (byte) 0;
        gi0Var2.C0 = (byte) 0;
        gi0Var.N = false;
        gi0Var2.N = true;
        pn1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        nn1 nn1Var;
        sjb sjbVar = this.r;
        if (sjbVar == null || (nn1Var = sjbVar.d) == null || nn1Var.a == null) {
            return;
        }
        pn1 pn1Var = this.d;
        TextView textView = pn1Var.d;
        gi0 gi0Var = this.b;
        pn1Var.b(gi0Var.getStartDate(), gi0Var.getEndDate());
        TextView textView2 = pn1Var.a;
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
            textView.setPivotY(an.M(40.0f));
            textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
        } else {
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView.setAlpha(0.0f);
        }
        gi0Var.x0.f.setAlpha(1.0f);
        gi0 gi0Var2 = this.c;
        gi0Var2.setHeader(null);
        long selectedDate = gi0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        gi0Var.setVisibility(0);
        gi0Var2.d();
        gi0Var2.setHeader(null);
        gi0Var.setHeader(pn1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new ojb(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                pjb pjbVar = (pjb) obj;
                pjbVar.a.animate().alpha(1.0f).start();
                pjbVar.a.c = true;
            }
            a.start();
            return;
        }
        gi0Var2.setVisibility(4);
        gi0Var.N = true;
        gi0Var2.N = false;
        gi0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            pjb pjbVar2 = (pjb) obj2;
            pjbVar2.a.setAlpha(1.0f);
            pjbVar2.a.c = true;
        }
    }

    @Override // ypd
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(sjb sjbVar) {
    }
}
