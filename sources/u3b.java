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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class u3b extends FrameLayout implements hqb {
    public final Window a;
    public final pf0 b;
    public final pf0 c;
    public final sk1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final ot8 h;
    public final ArrayList n;
    public w3b r;
    public final int s;

    public u3b(Context context, int i, of0 of0Var, kqb kqbVar) {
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
        LinearLayout j = ck9.j(context, 1);
        byte b3 = 12;
        this.h = new ot8(context, (byte) 12);
        sk1 sk1Var = new sk1(getContext(), kqbVar);
        this.d = sk1Var;
        u89 u89Var = new u89();
        TextView textView = sk1Var.d;
        textView.setOnTouchListener(u89Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: q3b
            public final /* synthetic */ u3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                u3b u3bVar = this.b;
                switch (b4) {
                    case 0:
                        u3bVar.h(true);
                        break;
                    case 1:
                        u3bVar.c();
                        break;
                    default:
                        u3bVar.c.c(false);
                        break;
                }
            }
        });
        final byte b4 = 2;
        if (i == 1) {
            this.b = new dq3(getContext(), kqbVar);
            pf0 dq3Var = new dq3(getContext(), kqbVar);
            this.c = dq3Var;
            dq3Var.u0.E = true;
            pf0Var = dq3Var;
        } else if (i == 2) {
            this.b = new rsa(getContext(), kqbVar);
            pf0 rsaVar = new rsa(getContext(), kqbVar);
            this.c = rsaVar;
            rsaVar.u0.E = true;
            pf0Var = rsaVar;
        } else if (i == 3) {
            le0 le0Var = new le0(getContext(), null);
            le0Var.x0 = true;
            le0Var.y0 = true;
            this.b = le0Var;
            pf0 t56Var = new t56(getContext(), null);
            this.c = t56Var;
            t56Var.u0.E = true;
            pf0Var = t56Var;
        } else if (i == 4) {
            vsa vsaVar = new vsa(getContext());
            this.b = vsaVar;
            vsaVar.u0.F = true;
            tf8 tf8Var = new tf8(getContext());
            tf8Var.N1 = -1;
            tf8Var.O1 = new RectF();
            tf8Var.Q1 = gl.M(9.0f);
            tf8Var.R1 = gl.M(13.0f);
            tf8Var.S1 = new String[101];
            tf8Var.U1 = 1.0f;
            tf8Var.V1 = 0;
            tf8Var.W1 = -1;
            tf8Var.X1 = -1;
            for (int i2 = 1; i2 <= 100; i2++) {
                tf8Var.S1[i2] = dp1.n(i2, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            tf8Var.P1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            tf8Var.i1 = true;
            this.c = tf8Var;
            pf0Var = tf8Var;
        } else if (i != 5) {
            this.b = new t56(getContext(), null);
            pf0 t56Var2 = new t56(getContext(), null);
            this.c = t56Var2;
            t56Var2.u0.E = true;
            pf0Var = t56Var2;
        } else {
            this.b = new s56(getContext(), null);
            pf0 s56Var = new s56(getContext(), null);
            this.c = s56Var;
            s56Var.u0.E = true;
            pf0Var = s56Var;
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
        frameLayout.addView(radialProgressView, que.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, que.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        nrb.X(textView2, pqb.s5, kqbVar);
        this.b.setDateSelectionListener(new qia(this, b3));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new u89());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) { // from class: q3b
            public final /* synthetic */ u3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b2;
                u3b u3bVar = this.b;
                switch (b42) {
                    case 0:
                        u3bVar.h(true);
                        break;
                    case 1:
                        u3bVar.c();
                        break;
                    default:
                        u3bVar.c.c(false);
                        break;
                }
            }
        });
        pf0Var.u0.setOnClickListener(new View.OnClickListener(this) { // from class: q3b
            public final /* synthetic */ u3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                u3b u3bVar = this.b;
                switch (b42) {
                    case 0:
                        u3bVar.h(true);
                        break;
                    case 1:
                        u3bVar.c();
                        break;
                    default:
                        u3bVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        pf0Var.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, que.c(52.0f, -1));
        j.addView(frameLayout, que.c(-2.0f, -1));
        j.addView(this.h, que.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        pf0 pf0Var = this.b;
        pf0Var.K = false;
        pf0 pf0Var2 = this.c;
        pf0Var2.K = false;
        pf0Var.z0 = (byte) 2;
        pf0Var2.z0 = (byte) 1;
        final q5c q5cVar = new q5c();
        wk1 wk1Var = pf0Var.h0;
        q5cVar.b = wk1Var.l;
        q5cVar.a = wk1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        q5cVar.c = this.r.d.b[binarySearch];
        pf0Var2.setVisibility(0);
        pf0Var2.A0 = q5cVar;
        pf0Var.A0 = q5cVar;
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
        pf0Var.q(q5cVar);
        pf0Var2.q(q5cVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: r3b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                u3b u3bVar = u3b.this;
                pf0 pf0Var3 = u3bVar.b;
                float f6 = pf0Var3.G0;
                wk1 wk1Var2 = pf0Var3.h0;
                float f7 = wk1Var2.l;
                float f8 = wk1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - pf0.l1;
                RectF rectF = pf0Var3.I0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                q5c q5cVar2 = q5cVar;
                q5cVar2.e = height;
                q5cVar2.d = (pf0Var3.H0 * q5cVar2.c) - f9;
                q5cVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf0 pf0Var4 = u3bVar.c;
                pf0Var4.invalidate();
                pf0Var4.q(q5cVar2);
                pf0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new g94());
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
        w3b w3bVar = this.r;
        if (w3bVar != null && (qk1Var = w3bVar.d) != null && (arrayList = qk1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((pk1) this.r.d.d.get(i2)).g < 0 || !pqb.d1(((pk1) this.r.d.d.get(i2)).g)) {
                    double h = en2.h(pqb.w0(null, pqb.d6, false));
                    w3b w3bVar2 = this.r;
                    i = h < 0.5d ? ((pk1) w3bVar2.d.d.get(i2)).i : ((pk1) w3bVar2.d.d.get(i2)).h;
                } else {
                    i = pqb.w0(null, ((pk1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    ol4 ol4Var = ((t3b) arrayList2.get(i2)).a;
                    ol4Var.getClass();
                    ol4Var.r = pqb.w0(null, pqb.d6, false);
                    ol4Var.w = -1;
                    ol4Var.s = i;
                    ol4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(pqb.w0(null, pqb.h6, false));
        this.f.setTextColor(pqb.w0(null, pqb.s5, false));
    }

    public final void e(w3b w3bVar, boolean z) {
        if (w3bVar != null) {
            String str = w3bVar.j;
            sk1 sk1Var = this.d;
            sk1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            pf0 pf0Var = this.b;
            pf0Var.setLandscape(z2);
            ArrayList arrayList = pf0Var.d;
            wk1 wk1Var = pf0Var.h0;
            pf0 pf0Var2 = this.c;
            pf0Var2.setLandscape(z2);
            this.r = w3bVar;
            boolean z3 = w3bVar.l;
            ArrayList arrayList2 = this.n;
            ot8 ot8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (z3 || w3bVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = w3bVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                ot8Var.removeAllViews();
                arrayList2.clear();
                pf0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            s36 s36Var = pf0Var.u0;
            boolean z4 = w3bVar.n;
            s36Var.a = z4;
            sk1Var.c(!z4);
            if (w3bVar.d == null && w3bVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(w3bVar);
                pf0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (pf0Var.D(w3bVar.d) && w3bVar.h) {
                wk1Var.k = 0.0f;
                wk1Var.l = 1.0f;
                wk1Var.a.A(true, false, false);
            }
            sk1Var.setUseWeekInterval(w3bVar.o);
            pf0Var.u0.setUseWeek(w3bVar.o);
            s36 s36Var2 = pf0Var.u0;
            s36Var2.G = this.r.g != null || this.s == 4;
            pf0Var2.u0.G = false;
            s36Var2.setEnabled(s36Var2.G);
            s36 s36Var3 = pf0Var2.u0;
            s36Var3.setEnabled(s36Var3.G);
            int size = arrayList.size();
            ot8Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    r56 r56Var = (r56) arrayList.get(i);
                    t3b t3bVar = new t3b(this, i);
                    t3bVar.b = r56Var;
                    String str3 = r56Var.a.d;
                    ol4 ol4Var = t3bVar.a;
                    ol4Var.setText(str3);
                    ol4Var.a(r56Var.n, false);
                    ol4Var.setOnTouchListener(new u89());
                    ol4Var.setOnClickListener(new sz8(t3bVar, r56Var, (byte) 23));
                    ol4Var.setOnLongClickListener(new v0(t3bVar, r56Var, (byte) 7));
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
                q5c q5cVar = new q5c();
                pf0Var.A0 = q5cVar;
                q5cVar.f = 0.0f;
                ofFloat.addUpdateListener(new hoa(this, (byte) 9));
                ofFloat.addListener(new s3b(this, (byte) 2));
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
                        boolean z2 = ((t3b) arrayList.get(i)).a.b;
                        ((r56) arrayList2.get(i3)).n = z2;
                        ((r56) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((t3b) arrayList.get(i)).a.c = true;
                        ((t3b) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((t3b) arrayList.get(i)).a.c = false;
                    ((t3b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((t3b) arrayList.get(i4)).a.c = true;
                    ((t3b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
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
            a.addListener(new s3b(this, objArr2 == true ? 1 : 0));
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
        w3b w3bVar = this.r;
        if (w3bVar == null || (qk1Var = w3bVar.d) == null || qk1Var.a == null) {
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
            textView.setPivotY(gl.M(40.0f));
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
            a.addListener(new s3b(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t3b t3bVar = (t3b) obj;
                t3bVar.a.animate().alpha(1.0f).start();
                t3bVar.a.c = true;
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
            t3b t3bVar2 = (t3b) obj2;
            t3bVar2.a.setAlpha(1.0f);
            t3bVar2.a.c = true;
        }
    }

    @Override // hqb
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(w3b w3bVar) {
    }
}
